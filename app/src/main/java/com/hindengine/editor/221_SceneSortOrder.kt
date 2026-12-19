package com.hindengine.editor

/** Phase 221: Scene runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object SceneSortOrder {
    /** Returns a safe, bounded value suitable for the scene subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(-32768.0, 32767.0)
    }
}
