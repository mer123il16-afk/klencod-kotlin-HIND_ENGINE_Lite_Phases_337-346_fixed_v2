package com.hindengine.editor

/** Phase 241: Physics runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object PhysicsPenetrationSlop {
    /** Returns a safe, bounded value suitable for the physics subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 0.1)
    }
}
