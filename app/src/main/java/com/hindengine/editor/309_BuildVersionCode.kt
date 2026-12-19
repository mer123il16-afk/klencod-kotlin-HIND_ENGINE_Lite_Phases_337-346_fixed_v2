package com.hindengine.editor

/** Phase 309: Build runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object BuildVersionCode {
    /** Returns a safe, bounded value suitable for the build subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(1.0, 2100000000.0)
    }
}
