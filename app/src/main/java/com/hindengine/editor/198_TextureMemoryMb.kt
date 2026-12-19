package com.hindengine.editor

/** Phase 198: Texture runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object TextureMemoryMb {
    /** Returns a safe, bounded value suitable for the texture subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return maxOf(0.0, safe) * 4.0 / 1048576.0
    }
}
