package com.hindengine.editor

/** Phase 235: Physics runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object PhysicsFriction {
    /** Returns a safe, bounded value suitable for the physics subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 2.0)
    }
}
