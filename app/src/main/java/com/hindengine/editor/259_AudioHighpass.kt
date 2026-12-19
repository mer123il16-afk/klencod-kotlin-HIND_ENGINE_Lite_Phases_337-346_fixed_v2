package com.hindengine.editor

/** Phase 259: Audio runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object AudioHighpass {
    /** Returns a safe, bounded value suitable for the audio subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(20.0, 20000.0)
    }
}
