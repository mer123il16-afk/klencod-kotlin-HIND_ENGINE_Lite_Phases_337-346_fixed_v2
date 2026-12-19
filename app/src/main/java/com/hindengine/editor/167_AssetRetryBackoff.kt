package com.hindengine.editor

/** Phase 167: Asset runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AssetRetryBackoff {
    /** Returns a safe, bounded value suitable for the asset subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return minOf(30.0, maxOf(0.0, safe) * 1.8)
    }
}
