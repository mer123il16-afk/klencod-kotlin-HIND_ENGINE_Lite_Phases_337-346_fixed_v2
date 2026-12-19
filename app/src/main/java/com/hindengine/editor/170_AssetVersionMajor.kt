package com.hindengine.editor

/** Phase 170: Asset runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AssetVersionMajor {
    /** Returns a safe, bounded value suitable for the asset subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return kotlin.math.floor(maxOf(0.0, safe))
    }
}
