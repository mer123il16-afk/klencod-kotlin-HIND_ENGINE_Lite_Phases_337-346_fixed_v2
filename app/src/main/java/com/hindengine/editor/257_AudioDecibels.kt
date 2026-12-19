package com.hindengine.editor

/** Phase 257: Audio runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AudioDecibels {
    /** Returns a safe, bounded value suitable for the audio subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(-80.0, 12.0)
    }
}
