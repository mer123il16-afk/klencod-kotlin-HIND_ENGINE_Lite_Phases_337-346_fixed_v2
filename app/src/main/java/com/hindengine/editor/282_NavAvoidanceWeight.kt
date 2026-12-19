package com.hindengine.editor

/** Phase 282: Navigation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object NavAvoidanceWeight {
    /** Returns a safe, bounded value suitable for the navigation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 5.0)
    }
}
