package com.hindengine.editor

/** Phase 252: Animation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AnimationAdditiveWeight {
    /** Returns a safe, bounded value suitable for the animation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(-1.0, 1.0)
    }
}
