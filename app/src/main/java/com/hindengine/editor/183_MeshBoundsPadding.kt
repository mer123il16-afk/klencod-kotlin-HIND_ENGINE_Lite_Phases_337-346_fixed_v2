package com.hindengine.editor

/** Phase 183: Mesh runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object MeshBoundsPadding {
    /** Returns a safe, bounded value suitable for the mesh subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return maxOf(0.0, safe)
    }
}
