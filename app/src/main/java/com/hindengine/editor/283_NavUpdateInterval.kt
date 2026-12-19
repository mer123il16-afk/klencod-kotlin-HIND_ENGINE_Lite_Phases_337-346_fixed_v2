package com.hindengine.editor

/** Phase 283: Navigation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object NavUpdateInterval {
    /** Returns a safe, bounded value suitable for the navigation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.02, 5.0)
    }
}
