package com.hindengine.editor

/** Phase 205: Camera runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object CameraNearPlane {
    /** Returns a safe, bounded value suitable for the camera subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.001, 10.0)
    }
}
