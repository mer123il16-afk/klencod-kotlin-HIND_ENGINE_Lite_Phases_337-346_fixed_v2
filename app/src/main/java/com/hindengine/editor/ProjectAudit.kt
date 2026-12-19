package com.hindengine.editor

import java.io.File

 data class ProjectAuditReport(
    val root: String,
    val fileCount: Int,
    val totalBytes: Long,
    val scenes: Int,
    val models: Int,
    val textures: Int,
    val audio: Int,
    val warnings: List<String>,
    val errors: List<String>
) {
    val isHealthy: Boolean get() = errors.isEmpty()
}

object ProjectAudit {
    private const val MAX_FILES = 50_000
    private const val MAX_BYTES = 8L * 1024L * 1024L * 1024L
    private val modelExt = setOf("glb", "gltf", "obj", "fbx")
    private val textureExt = setOf("png", "jpg", "jpeg", "webp", "tga", "ktx", "ktx2")
    private val audioExt = setOf("wav", "ogg", "mp3", "m4a", "flac")

    fun scan(project: File): ProjectAuditReport {
        val errors = mutableListOf<String>()
        val warnings = mutableListOf<String>()
        if (!project.exists() || !project.isDirectory) {
            return ProjectAuditReport(project.absolutePath, 0, 0, 0, 0, 0, 0, emptyList(), listOf("مسار المشروع غير موجود أو ليس مجلداً"))
        }
        val root = try { project.canonicalFile } catch (t: Throwable) {
            return ProjectAuditReport(project.absolutePath, 0, 0, 0, 0, 0, 0, emptyList(), listOf("تعذر تحديد المسار الحقيقي: ${t.message}"))
        }
        var count = 0
        var bytes = 0L
        var scenes = 0
        var models = 0
        var textures = 0
        var audio = 0
        val stack = ArrayDeque<File>()
        val visitedDirectories = mutableSetOf<String>()
        stack.add(root)
        while (stack.isNotEmpty()) {
            val dir = stack.removeLast()
            if (!visitedDirectories.add(dir.canonicalPath)) { warnings += "تم تجاهل مسار مجلد مكرر أو رابط دائري: ${dir.name}"; continue }
            val children = dir.listFiles()
            if (children == null) { warnings += "تعذر قراءة المجلد: ${dir.name}"; continue }
            for (child in children) {
                val canonical = try { child.canonicalFile } catch (_: Throwable) { errors += "مسار غير قابل للتحقق: ${child.name}"; continue }
                if (canonical != root && !canonical.path.startsWith(root.path + File.separator)) {
                    errors += "مسار خارج مجلد المشروع: ${child.name}"
                    continue
                }
                if (child.isDirectory) {
                    if (child.name !in setOf(".git", ".gradle", "build", ".idea")) stack.add(child)
                    continue
                }
                if (!child.isFile) continue
                count++
                bytes += child.length().coerceAtLeast(0L)
                when (child.extension.lowercase()) {
                    "hscene" -> scenes++
                    in modelExt -> models++
                    in textureExt -> textures++
                    in audioExt -> audio++
                }
                if (count > MAX_FILES) { errors += "تجاوز المشروع الحد الوقائي لعدد الملفات ($MAX_FILES)"; stack.clear(); break }
                if (bytes > MAX_BYTES) { errors += "تجاوز المشروع الحد الوقائي للحجم (8 GiB)"; stack.clear(); break }
            }
        }
        if (scenes == 0) warnings += "لم يتم العثور على مشاهد .hscene"
        if (models == 0) warnings += "لم يتم العثور على نماذج ثلاثية الأبعاد"
        if (!File(root, "Assets").exists() && !File(root, "assets").exists()) warnings += "مجلد Assets غير موجود بالاسم المعتاد"
        return ProjectAuditReport(root.path, count, bytes, scenes, models, textures, audio, warnings.distinct(), errors.distinct())
    }
}
