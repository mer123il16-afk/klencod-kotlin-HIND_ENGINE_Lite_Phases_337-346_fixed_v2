package com.hindengine.editor

/** Phase 171: Asset runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AssetHashBucket {
    /** Returns a safe, bounded value suitable for the asset subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return (kotlin.math.abs(safe.toLong()) % 4096L).toDouble()
    }
}
