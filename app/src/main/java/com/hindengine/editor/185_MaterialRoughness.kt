package com.hindengine.editor

/** Phase 185: Material runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object MaterialRoughness {
    /** Returns a safe, bounded value suitable for the material subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.04, 1.0)
    }
}
