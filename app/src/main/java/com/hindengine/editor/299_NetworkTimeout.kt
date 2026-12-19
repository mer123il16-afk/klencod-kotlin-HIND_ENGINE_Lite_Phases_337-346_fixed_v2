package com.hindengine.editor

/** Phase 299: Network runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object NetworkTimeout {
    /** Returns a safe, bounded value suitable for the network subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.1, 120.0)
    }
}
