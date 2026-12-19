package com.hindengine.editor

object AssetPathPolicy {
    fun normalize(path: String): String? {
        val p = path.trim().replace('\\','/')
        if (p.isEmpty() || p.startsWith('/') || Regex("^[A-Za-z]:").containsMatchIn(p)) return null
        val parts = p.split('/')
        if (parts.any { it.isEmpty() || it == "." || it == ".." || it.any(Char::isISOControl) }) return null
        return parts.joinToString("/")
    }
}
