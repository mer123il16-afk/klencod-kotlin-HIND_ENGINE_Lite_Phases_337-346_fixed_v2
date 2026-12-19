package com.hindengine.editor

/** Phase 311: Build runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object BuildRetry {
    /** Returns a safe, bounded value suitable for the build subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 10.0)
    }
}
