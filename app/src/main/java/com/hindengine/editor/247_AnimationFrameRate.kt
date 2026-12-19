package com.hindengine.editor

/** Phase 247: Animation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AnimationFrameRate {
    /** Returns a safe, bounded value suitable for the animation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(1.0, 240.0)
    }
}
