package com.hindengine.editor

/** Phase 280: Navigation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object NavHeuristicWeight {
    /** Returns a safe, bounded value suitable for the navigation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 10.0)
    }
}
