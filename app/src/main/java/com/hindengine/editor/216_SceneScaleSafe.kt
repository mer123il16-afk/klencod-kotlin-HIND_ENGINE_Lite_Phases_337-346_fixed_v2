package com.hindengine.editor

/** Phase 216: Scene runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object SceneScaleSafe {
    /** Returns a safe, bounded value suitable for the scene subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return if (kotlin.math.abs(safe) < 0.0001) 0.0001 else safe
    }
}
