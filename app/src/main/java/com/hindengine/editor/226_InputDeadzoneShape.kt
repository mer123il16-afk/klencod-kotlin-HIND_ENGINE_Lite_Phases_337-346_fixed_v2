package com.hindengine.editor

/** Phase 226: Input runtime/editor parameter policy. Pure Kotlin, Android-independent. */
object InputDeadzoneShape {
    /** Returns a safe, bounded value suitable for the input subsystem. */
    fun process(value: Double): Double {
        val safe = if (value.isFinite()) value else 0.0
        return if (kotlin.math.abs(safe) < 0.15) 0.0 else (kotlin.math.abs(safe) - 0.15) / 0.85 * kotlin.math.sign(safe)
    }
}
