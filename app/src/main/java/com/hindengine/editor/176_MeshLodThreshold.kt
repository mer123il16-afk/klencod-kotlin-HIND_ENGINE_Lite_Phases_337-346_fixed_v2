package com.hindengine.editor

/** Phase 176: Mesh runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object MeshLodThreshold {
    /** Returns a safe, bounded value suitable for the mesh subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 1.0)
    }
}
