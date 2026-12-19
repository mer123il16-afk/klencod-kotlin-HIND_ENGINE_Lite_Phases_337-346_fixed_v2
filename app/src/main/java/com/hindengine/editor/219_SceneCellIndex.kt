package com.hindengine.editor

/** Phase 219: Scene runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object SceneCellIndex {
    /** Returns a safe, bounded value suitable for the scene subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return kotlin.math.floor(safe)
    }
}
