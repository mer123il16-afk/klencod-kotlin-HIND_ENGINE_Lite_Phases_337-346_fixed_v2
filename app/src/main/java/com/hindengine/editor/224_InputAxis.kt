package com.hindengine.editor

/** Phase 224: Input runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object InputAxis {
    /** Returns a safe, bounded value suitable for the input subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(-1.0, 1.0)
    }
}
