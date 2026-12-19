package com.hindengine.editor

/** Phase 200: Texture runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object TextureWrapRepeat {
    /** Returns a safe, bounded value suitable for the texture subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe - kotlin.math.floor(safe)
    }
}
