package com.hindengine.editor

/** Phase 199: Texture runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object TextureUvOffset {
    /** Returns a safe, bounded value suitable for the texture subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe - kotlin.math.floor(safe)
    }
}
