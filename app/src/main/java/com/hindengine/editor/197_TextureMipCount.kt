package com.hindengine.editor

/** Phase 197: Texture runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object TextureMipCount {
    /** Returns a safe, bounded value suitable for the texture subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return kotlin.math.floor(kotlin.math.ln(maxOf(1.0, safe)) / kotlin.math.ln(2.0)) + 1.0
    }
}
