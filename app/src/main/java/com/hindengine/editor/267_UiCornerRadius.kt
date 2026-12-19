package com.hindengine.editor

/** Phase 267: UI runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object UiCornerRadius {
    /** Returns a safe, bounded value suitable for the ui subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return maxOf(0.0, safe)
    }
}
