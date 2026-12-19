package com.hindengine.editor

/** Phase 180: Mesh runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object MeshTangentHandedness {
    /** Returns a safe, bounded value suitable for the mesh subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return if (safe < 0.0) -1.0 else 1.0
    }
}
