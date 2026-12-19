package com.hindengine.editor

/** Phase 237: Physics runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object PhysicsGravityScale {
    /** Returns a safe, bounded value suitable for the physics subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(-10.0, 10.0)
    }
}
