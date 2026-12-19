package com.hindengine.editor

/** Phase 255: Audio runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AudioPitch {
    /** Returns a safe, bounded value suitable for the audio subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(0.25, 4.0)
    }
}
