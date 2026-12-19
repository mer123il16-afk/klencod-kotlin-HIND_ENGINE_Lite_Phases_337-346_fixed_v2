package com.hindengine.editor

/** Phase 182: Mesh runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object MeshMorphWeight {
    /** Returns a safe, bounded value suitable for the mesh subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(-1.0, 1.0)
    }
}
