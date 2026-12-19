package com.hindengine.editor

/** Phase 222: Scene runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object SceneVisibility {
    /** Returns a safe, bounded value suitable for the scene subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return if (safe > 0.0) 1.0 else 0.0
    }
}
