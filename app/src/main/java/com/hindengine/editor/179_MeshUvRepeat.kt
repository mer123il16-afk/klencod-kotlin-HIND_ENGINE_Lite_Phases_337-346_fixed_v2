package com.hindengine.editor

/** Phase 179: Mesh runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object MeshUvRepeat {
    /** Returns a safe, bounded value suitable for the mesh subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe - kotlin.math.floor(safe)
    }
}
