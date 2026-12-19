package com.hindengine.editor

import android.content.Context
import android.net.Uri
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.security.MessageDigest

object AssetDatabase {
    private const val MAX_BYTES = 256L * 1024L * 1024L
    data class Imported(val file: File, val info: GlbInfo, val sha256: String)

    fun importGlb(context: Context, project: File, uri: Uri): Imported {
        val name = safeName(queryName(context, uri) ?: "model.glb")
        require(name.endsWith(".glb", true)) { "المرحلة الحالية تستورد ملفات GLB فقط" }
        val dir = File(project, "Assets/Models")
        require(dir.canonicalPath.startsWith(project.canonicalPath + File.separator))
        check(dir.exists() || dir.mkdirs()) { "تعذر إنشاء مجلد Assets/Models" }
        val target = uniqueFile(dir, name)
        val temp = File(dir, target.name + ".part")
        try {
            val digest = MessageDigest.getInstance("SHA-256")
            var total = 0L
            val input = requireNotNull(context.contentResolver.openInputStream(uri)) { "تعذر فتح الملف" }
            input.use { stream ->
                temp.outputStream().buffered().use { output ->
                    val buffer = ByteArray(64 * 1024)
                    while (true) {
                        val n = stream.read(buffer)
                        if (n < 0) break
                        total += n
                        require(total <= MAX_BYTES) { "حجم الملف يتجاوز 256MB" }
                        digest.update(buffer, 0, n)
                        output.write(buffer, 0, n)
                    }
                }
            }
            require(total >= 20) { "الملف فارغ أو غير صالح" }
            val info = GlbInspector.inspect(temp)
            check(temp.renameTo(target)) { "تعذر تثبيت الملف المستورد" }
            val hash = digest.digest().joinToString("") { "%02x".format(it) }
            updateCatalog(project, target, info, hash)
            return Imported(target, info, hash)
        } catch (t: Throwable) {
            temp.delete()
            throw t
        }
    }

    fun list(project: File): JSONArray {
        val file = File(project, "AssetDatabase/catalog.json")
        if (!file.isFile) return JSONArray()
        return try { JSONObject(file.readText()).optJSONArray("assets") ?: JSONArray() } catch (_: Exception) { JSONArray() }
    }

    private fun updateCatalog(project: File, asset: File, info: GlbInfo, hash: String) {
        val dbDir = File(project, "AssetDatabase")
        check(dbDir.exists() || dbDir.mkdirs())
        val catalog = File(dbDir, "catalog.json")
        val root = if (catalog.isFile) try { JSONObject(catalog.readText()) } catch (_: Exception) { JSONObject() } else JSONObject()
        val old = root.optJSONArray("assets") ?: JSONArray()
        val next = JSONArray()
        for (i in 0 until old.length()) {
            val item = old.optJSONObject(i) ?: continue
            if (item.optString("path") != asset.relativeTo(project).path.replace(File.separatorChar, '/')) next.put(item)
        }
        next.put(JSONObject().put("id", hash.take(16)).put("path", asset.relativeTo(project).path.replace(File.separatorChar, '/'))
            .put("type", "model/glb").put("sha256", hash).put("bytes", info.fileBytes)
            .put("meshes", info.meshCount).put("primitives", info.primitiveCount).put("vertices", info.vertexCount)
            .put("indices", info.indexCount).put("materials", info.materialCount).put("nodes", info.nodeCount))
        val tmp = File(dbDir, "catalog.json.tmp")
        tmp.writeText(JSONObject().put("catalog_version", 1).put("assets", next).toString(2))
        if (catalog.exists()) catalog.delete()
        check(tmp.renameTo(catalog)) { "تعذر حفظ Asset Database" }
    }

    private fun queryName(context: Context, uri: Uri): String? = try {
        context.contentResolver.query(uri, arrayOf(android.provider.OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
            if (it.moveToFirst()) it.getString(0) else null
        }
    } catch (_: Exception) { null }

    private fun safeName(raw: String): String {
        val base = raw.substringAfterLast('/').substringAfterLast('\\').replace(Regex("[^A-Za-z0-9._-]"), "_")
        require(base.isNotBlank() && base.length <= 120) { "اسم الملف غير صالح" }
        return base
    }

    private fun uniqueFile(dir: File, name: String): File {
        var f = File(dir, name); var n = 1
        while (f.exists()) { val stem = name.substringBeforeLast('.'); f = File(dir, "${stem}_$n.glb"); n++ }
        return f
    }
}
