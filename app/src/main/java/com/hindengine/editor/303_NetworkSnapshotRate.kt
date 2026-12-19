package com.hindengine.editor

/** Phase 303: Network runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object NetworkSnapshotRate {
    /** Returns a safe, bounded value suitable for the network subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(1.0, 60.0)
    }
}
