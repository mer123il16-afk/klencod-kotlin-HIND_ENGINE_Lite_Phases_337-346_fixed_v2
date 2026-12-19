package com.hindengine.editor

/** Phase 213: Camera runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object CameraExposure {
    /** Returns a safe, bounded value suitable for the camera subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(-10.0, 10.0)
    }
}
