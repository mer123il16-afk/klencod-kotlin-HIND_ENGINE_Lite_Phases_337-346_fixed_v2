package com.hindengine.editor

/** Phase 209: Camera runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object CameraYaw {
    /** Returns a safe, bounded value suitable for the camera subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return ((safe % 360.0) + 360.0) % 360.0
    }
}
