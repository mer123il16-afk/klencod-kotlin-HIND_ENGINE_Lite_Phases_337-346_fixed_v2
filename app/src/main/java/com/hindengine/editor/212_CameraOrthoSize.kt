package com.hindengine.editor

/** Phase 212: Camera runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object CameraOrthoSize {
    /** Returns a safe, bounded value suitable for the camera subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.1, 10000.0)
    }
}
