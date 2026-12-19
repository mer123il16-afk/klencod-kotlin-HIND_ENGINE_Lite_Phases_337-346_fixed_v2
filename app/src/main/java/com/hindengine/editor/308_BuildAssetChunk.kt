package com.hindengine.editor

/** Phase 308: Build runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object BuildAssetChunk {
    /** Returns a safe, bounded value suitable for the build subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(1.0, 1024.0)
    }
}
