package com.hindengine.editor

/** Phase 288: Runtime runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object RuntimePoolCapacity {
    /** Returns a safe, bounded value suitable for the runtime subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 1000000.0)
    }
}
