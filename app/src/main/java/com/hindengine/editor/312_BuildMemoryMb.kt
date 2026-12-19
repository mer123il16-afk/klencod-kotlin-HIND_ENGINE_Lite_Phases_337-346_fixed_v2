package com.hindengine.editor

/** Phase 312: Build runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object BuildMemoryMb {
    /** Returns a safe, bounded value suitable for the build subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(256.0, 32768.0)
    }
}
