package com.hindengine.editor

/** Phase 223: Scene runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object SceneLocalOpacity {
    /** Returns a safe, bounded value suitable for the scene subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 1.0)
    }
}
