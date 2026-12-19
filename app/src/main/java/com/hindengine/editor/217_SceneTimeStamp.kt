package com.hindengine.editor

/** Phase 217: Scene runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object SceneTimeStamp {
    /** Returns a safe, bounded value suitable for the scene subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return maxOf(0.0, safe)
    }
}
