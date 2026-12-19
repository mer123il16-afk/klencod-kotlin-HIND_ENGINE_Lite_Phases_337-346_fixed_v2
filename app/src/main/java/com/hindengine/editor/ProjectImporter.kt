package com.hindengine.editor

import android.content.Context
import android.net.Uri
import org.json.JSONObject
import java.io.File
import java.util.zip.ZipInputStream

/** Safe importer for the first HIND project format. Extraction is constrained to one project directory. */
object ProjectImporter {
    data class Result(val projectDir: File, val projectName: String, val startScene: String, val files: Int, val warnings: List<String>)

    fun importZip(context: Context, uri: Uri): Result {
        val root = File(context.filesDir, "projects").apply { mkdirs() }
        val projectDir = File(root, "Imported_${System.currentTimeMillis()}").apply { mkdirs() }
        var count = 0
        var totalBytes = 0L
        val maxEntries = 5000
        val maxTotalBytes = 256L * 1024 * 1024
        val warnings = mutableListOf<String>()
        try {
            context.contentResolver.openInputStream(uri).use { raw ->
                requireNotNull(raw) { "تعذر فتح ملف ZIP" }
                ZipInputStream(raw).use { zip ->
                    var entry = zip.nextEntry
                    while (entry != null) {
                        count++
                        require(count <= maxEntries) { "المشروع يحتوي ملفات أكثر من الحد المسموح" }
                        val name = entry.name.replace('\\', '/')
                        require(!name.startsWith('/') && !name.split('/').any { it == ".." } && !name.contains(':')) { "مسار غير آمن داخل ZIP: $name" }
                        if (!entry.isDirectory) {
                            val out = File(projectDir, name)
                            val canonicalRoot = projectDir.canonicalPath + File.separator
                            require(out.canonicalPath.startsWith(canonicalRoot)) { "مسار خارج مجلد المشروع" }
                            out.parentFile?.mkdirs()
                            out.outputStream().buffered().use { sink ->
                                val buffer = ByteArray(8192)
                                while (true) {
                                    val n = zip.read(buffer)
                                    if (n < 0) break
                                    totalBytes += n
                                    require(totalBytes <= maxTotalBytes) { "حجم المشروع بعد فك الضغط تجاوز 256MB" }
                                    sink.write(buffer, 0, n)
                                }
                            }
                        }
                        zip.closeEntry()
                        entry = zip.nextEntry
                    }
                }
            }
            val metadata = File(projectDir, "hind.json")
            require(metadata.isFile) { "هذا ليس مشروع HIND صالحاً: ملف hind.json غير موجود" }
            val json = JSONObject(metadata.readText())
            val name = json.optString("name", projectDir.name)
            val startScene = json.optString("startScene", "")
            if (startScene.isBlank()) warnings += "لم يتم تحديد مشهد البداية"
            val sceneFile = File(projectDir, "scenes/$startScene.hscene")
            if (startScene.isNotBlank() && !sceneFile.isFile) warnings += "مشهد البداية غير موجود: scenes/$startScene.hscene"
            return Result(projectDir, name, startScene, count, warnings)
        } catch (t: Throwable) {
            projectDir.deleteRecursively()
            throw t
        }
    }
}
