package com.hindengine.editor

/** Phase 206: Camera runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object CameraFarPlane {
    /** Returns a safe, bounded value suitable for the camera subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(1.0, 100000.0)
    }
}
