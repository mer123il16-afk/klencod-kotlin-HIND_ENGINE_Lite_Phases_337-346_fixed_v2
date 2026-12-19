package com.hindengine.editor

/** Phase 250: Animation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AnimationRootMotion {
    /** Returns a safe, bounded value suitable for the animation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(-100.0, 100.0)
    }
}
