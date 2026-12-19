package com.hindengine.editor

/** Phase 271: UI runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object UiScrollVelocity {
    /** Returns a safe, bounded value suitable for the ui subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(-5000.0, 5000.0)
    }
}
