package com.hindengine.editor

/** Phase 194: Texture runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object TextureDimension {
    /** Returns a safe, bounded value suitable for the texture subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(1.0, 16384.0)
    }
}
