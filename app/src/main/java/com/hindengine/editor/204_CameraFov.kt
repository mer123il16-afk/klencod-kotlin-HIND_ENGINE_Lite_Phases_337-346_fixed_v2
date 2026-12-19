package com.hindengine.editor

/** Phase 204: Camera runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object CameraFov {
    /** Returns a safe, bounded value suitable for the camera subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(10.0, 120.0)
    }
}
