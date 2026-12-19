package com.hindengine.editor

/** Phase 165: Asset runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AssetNameLength {
    /** Returns a safe, bounded value suitable for the asset subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 180.0)
    }
}
