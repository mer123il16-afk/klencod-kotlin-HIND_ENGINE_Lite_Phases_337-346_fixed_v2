package com.hindengine.editor

/** Phase 248: Animation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AnimationDuration {
    /** Returns a safe, bounded value suitable for the animation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return maxOf(0.0, safe)
    }
}
