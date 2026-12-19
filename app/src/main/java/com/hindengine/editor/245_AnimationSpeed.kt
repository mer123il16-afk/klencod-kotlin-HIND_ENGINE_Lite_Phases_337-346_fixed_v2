package com.hindengine.editor

/** Phase 245: Animation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AnimationSpeed {
    /** Returns a safe, bounded value suitable for the animation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(-10.0, 10.0)
    }
}
