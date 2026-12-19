package com.hindengine.editor

import android.content.Context
import android.net.Uri
import org.json.JSONObject
import java.io.File
import java.util.zip.ZipInputStream

/** Imports an external game's archive as a preserved project package. It never executes imported code. */
object ExternalProjectImporter {
    data class Report(
        val directory: File,
        val detectedEngine: String,
        val fileCount: Int,
        val glb: Int,
        val gltf: Int,
        val obj: Int,
        val scenes: Int,
        val scripts: Int,
        val warnings: List<String>,
        val convertedProject: File,
        val starterScene: File,
        val convertibleModels: Int
    )

    fun importZip(context: Context, uri: Uri): Report {
        val root = File(context.filesDir, "external_projects").apply { mkdirs() }
        val dir = File(root, "External_${System.currentTimeMillis()}").apply { mkdirs() }
        var entries = 0
        var bytes = 0L
        val warnings = mutableListOf<String>()
        try {
            val raw = context.contentResolver.openInputStream(uri) ?: error("تعذر فتح الملف")
            raw.use { input -> ZipInputStream(input).use { zip ->
                var entry = zip.nextEntry
                while (entry != null) {
                    entries++
                    require(entries <= 12000) { "عدد الملفات أكبر من الحد المسموح (12000)" }
                    val name = entry.name.replace('\\', '/')
                    require(name.isNotBlank() && !name.startsWith('/') && !name.split('/').any { it == ".." } && !name.contains(':')) { "مسار غير آمن داخل الأرشيف" }
                    if (!entry.isDirectory) {
                        val out = File(dir, name)
                        require(out.canonicalPath.startsWith(dir.canonicalPath + File.separator)) { "مسار استخراج غير آمن" }
                        out.parentFile?.mkdirs()
                        out.outputStream().buffered().use { sink ->
                            val buffer = ByteArray(16384)
                            while (true) {
                                val n = zip.read(buffer)
                                if (n < 0) break
                                bytes += n
                                require(bytes <= 512L * 1024 * 1024) { "حجم الملفات بعد فك الضغط تجاوز 512MB" }
                                sink.write(buffer, 0, n)
                            }
                        }
                    }
                    zip.closeEntry()
                    entry = zip.nextEntry
                }
            } }
            val files = dir.walkTopDown().filter { it.isFile }.toList()
            require(files.isNotEmpty()) { "الأرشيف فارغ" }
            val lower = files.map { it.relativeTo(dir).path.replace('\\', '/').lowercase() }
            val engine = when {
                lower.any { it.endsWith("project.godot") } -> "Godot"
                lower.any { it.endsWith("projectsettings/projectversion.txt") } -> "Unity"
                lower.any { it.endsWith(".uproject") } -> "Unreal Engine"
                lower.any { it.endsWith("hind.json") } -> "HIND Engine"
                else -> "مشروع عام / محرك غير محدد"
            }
            val glb = files.count { it.extension.equals("glb", true) }
            val gltf = files.count { it.extension.equals("gltf", true) }
            val obj = files.count { it.extension.equals("obj", true) }
            val scenes = files.count { it.extension.equals("tscn", true) || it.extension.equals("unity", true) || it.extension.equals("umap", true) || it.extension.equals("hscene", true) }
            val scripts = files.count { it.extension.lowercase() in setOf("cs", "gd", "cpp", "h", "lua", "kt", "js") }
            if (engine != "HIND Engine") warnings += "تم حفظ ملفات المشروع الأصلي، لكن تحويل المشاهد والسكربتات إلى صيغة HIND غير تلقائي حالياً."
            if (scripts > 0) warnings += "يوجد $scripts ملف سكربت. تم استيراده كملف فقط ولن يتم تشغيله داخل المحرك."
            if (glb + gltf + obj == 0) warnings += "لم يتم العثور على نماذج GLB/GLTF/OBJ معروفة في الأرشيف."
            val conversion = ExternalProjectConverter.createStarterProject(dir, engine)
            val report = JSONObject()
                .put("format", "hind-external-project")
                .put("detectedEngine", engine)
                .put("importedAt", System.currentTimeMillis())
                .put("fileCount", files.size)
                .put("archiveBytes", bytes)
                .put("status", "files_imported_starter_scene_created")
                .put("convertedProject", conversion.sceneFile.parentFile?.parentFile?.name ?: "HIND_Converted_Project")
                .put("starterScene", conversion.sceneFile.name)
                .put("convertibleModels", conversion.modelCount)
            File(dir, "hind_external_import_report.json").writeText(report.toString(2))
            warnings += conversion.notes
            return Report(dir, engine, files.size, glb, gltf, obj, scenes, scripts, warnings, conversion.sceneFile.parentFile!!.parentFile!!, conversion.sceneFile, conversion.modelCount)
        } catch (t: Throwable) {
            dir.deleteRecursively()
            throw t
        }
    }
}
