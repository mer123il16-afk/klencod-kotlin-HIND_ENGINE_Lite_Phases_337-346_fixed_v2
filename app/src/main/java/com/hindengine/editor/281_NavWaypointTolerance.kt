package com.hindengine.editor

/** Phase 281: Navigation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object NavWaypointTolerance {
    /** Returns a safe, bounded value suitable for the navigation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.001, 10.0)
    }
}
