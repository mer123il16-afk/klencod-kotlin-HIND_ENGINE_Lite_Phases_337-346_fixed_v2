package com.hindengine.editor

/** Phase 310: Build runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object BuildTimeout {
    /** Returns a safe, bounded value suitable for the build subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(1.0, 3600.0)
    }
}
