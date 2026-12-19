package com.hindengine.editor

import java.io.File

object AudioAssetSystem {
    private val allowed = setOf("wav", "mp3", "ogg", "m4a", "aac")
    fun import(sourceName: String, input: java.io.InputStream, project: File): File {
        val safe = sourceName.substringAfterLast('/').substringAfterLast('\\').replace(Regex("[^A-Za-z0-9._-]"), "_")
        require(safe.substringAfterLast('.', "").lowercase() in allowed) { "صيغة الصوت غير مدعومة. استخدم WAV أو MP3 أو OGG أو M4A أو AAC" }
        val dir=File(project,"Assets/Audio").apply { mkdirs() }
        var target=File(dir,safe); var n=1
        while(target.exists()) { target=File(dir,"${safe.substringBeforeLast('.')}_$n.${safe.substringAfterLast('.')}"); n++ }
        input.use { src -> target.outputStream().use { dst -> src.copyTo(dst) } }
        require(target.length() in 1..(100L*1024*1024)) { "حجم ملف الصوت غير مقبول (الحد 100 MB)" }
        return target
    }
    fun list(project: File): List<File> = File(project,"Assets/Audio").walkTopDown().filter { it.isFile && it.extension.lowercase() in allowed }.toList()
}
