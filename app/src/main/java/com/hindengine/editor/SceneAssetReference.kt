package com.hindengine.editor

import java.io.File

/** Safe, project-relative references for scene-linked assets. */
object SceneAssetReference {
    fun normalize(raw: String): String {
        val value = raw.replace('\\', '/').trim()
        require(value.isNotBlank()) { "مسار الأصل فارغ" }
        require(!value.startsWith('/') && !Regex("^[A-Za-z]:").containsMatchIn(value)) { "يجب أن يكون مسار الأصل نسبياً" }
        val parts = value.split('/')
        require(parts.none { it.isBlank() || it == "." || it == ".." }) { "مسار الأصل يحتوي على جزء غير مسموح" }
        require(parts.none { it.any { ch -> ch.code < 32 } }) { "مسار الأصل يحتوي على محارف تحكم" }
        return parts.joinToString("/")
    }

    fun resolve(project: File, raw: String): File {
        val relative = normalize(raw)
        val root = project.canonicalFile
        val target = File(root, relative).canonicalFile
        require(target.path.startsWith(root.path + File.separator)) { "مسار الأصل يخرج من مجلد المشروع" }
        return target
    }
}
