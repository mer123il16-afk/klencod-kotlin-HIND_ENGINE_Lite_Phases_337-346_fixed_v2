package com.hindengine.editor

/** Phase 287: Runtime runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object RuntimeMemoryBudget {
    /** Returns a safe, bounded value suitable for the runtime subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return maxOf(0.0, safe)
    }
}
