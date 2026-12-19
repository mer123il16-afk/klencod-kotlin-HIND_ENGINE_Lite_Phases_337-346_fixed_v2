package com.hindengine.editor

/** Phase 292: Runtime runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object RuntimeAutosaveSeconds {
    /** Returns a safe, bounded value suitable for the runtime subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return safe.coerceIn(5.0, 3600.0)
    }
}
