package com.hindengine.editor

/** Phase 244: Animation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AnimationNormalizedTime {
    /** Returns a safe, bounded value suitable for the animation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe - kotlin.math.floor(safe)
    }
}
