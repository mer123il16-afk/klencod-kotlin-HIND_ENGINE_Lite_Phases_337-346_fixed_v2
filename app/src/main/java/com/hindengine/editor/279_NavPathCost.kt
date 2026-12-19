package com.hindengine.editor

/** Phase 279: Navigation runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object NavPathCost {
    /** Returns a safe, bounded value suitable for the navigation subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return maxOf(0.0, safe)
    }
}
