package com.hindengine.editor

/** Phase 203: Texture runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object TextureLinearToGamma {
    /** Returns a safe, bounded value suitable for the texture subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return if (safe <= 0.0031308) safe * 12.92 else 1.055 * Math.pow(maxOf(0.0, safe), 1.0 / 2.4) - 0.055
    }
}
