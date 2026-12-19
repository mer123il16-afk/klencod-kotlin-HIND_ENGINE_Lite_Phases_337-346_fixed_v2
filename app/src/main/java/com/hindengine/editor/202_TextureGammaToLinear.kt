package com.hindengine.editor

/** Phase 202: Texture runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object TextureGammaToLinear {
    /** Returns a safe, bounded value suitable for the texture subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return if (safe <= 0.04045) safe / 12.92 else Math.pow((safe + 0.055) / 1.055, 2.4)
    }
}
