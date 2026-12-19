package com.hindengine.editor

/** Phase 262: Audio runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AudioPriority {
    /** Returns a safe, bounded value suitable for the audio subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.0, 256.0)
    }
}
