package com.hindengine.editor

/** Phase 301: Network runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object NetworkBandwidthKbps {
    /** Returns a safe, bounded value suitable for the network subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return maxOf(0.0, safe)
    }
}
