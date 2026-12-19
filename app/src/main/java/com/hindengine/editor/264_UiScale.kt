package com.hindengine.editor

/** Phase 264: UI runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object UiScale {
    /** Returns a safe, bounded value suitable for the ui subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.25, 4.0)
    }
}
