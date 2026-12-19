package com.hindengine.editor

/** Phase 251: Animation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AnimationTransitionSeconds {
    /** Returns a safe, bounded value suitable for the animation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 30.0)
    }
}
