package com.hindengine.editor

/** Phase 276: Navigation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object NavAgentHeight {
    /** Returns a safe, bounded value suitable for the navigation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.1, 100.0)
    }
}
