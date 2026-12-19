package com.hindengine.editor

/** Phase 249: Animation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AnimationWeight {
    /** Returns a safe, bounded value suitable for the animation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 1.0)
    }
}
