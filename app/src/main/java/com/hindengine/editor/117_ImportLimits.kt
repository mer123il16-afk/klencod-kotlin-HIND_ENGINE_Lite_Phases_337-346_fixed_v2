package com.hindengine.editor

data class ImportLimits(val maxFileBytes: Long = 64L shl 20, val maxVertices: Int = 500_000, val maxIndices: Int = 6_000_000, val maxImages: Int = 64) {
    init { require(maxFileBytes > 0 && maxVertices > 0 && maxIndices > 0 && maxImages >= 0) }
    fun acceptsFile(bytes: Long) = bytes in 1..maxFileBytes
}
