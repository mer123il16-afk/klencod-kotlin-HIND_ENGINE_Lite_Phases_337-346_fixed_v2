package com.hindengine.editor

/** Phase 234: Physics runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object PhysicsMass {
    /** Returns a safe, bounded value suitable for the physics subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return maxOf(0.0001, safe)
    }
}
