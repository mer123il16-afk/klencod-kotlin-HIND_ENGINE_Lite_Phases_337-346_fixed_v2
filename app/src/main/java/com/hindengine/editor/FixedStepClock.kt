package com.hindengine.editor

/** Fixed-step accumulator for stable simulation updates across variable render frame rates. */
class FixedStepClock(
    val stepSeconds: Double = 1.0 / 60.0,
    private val maxFrameDelta: Double = 0.25,
    private val maxStepsPerFrame: Int = 8
) {
    private var accumulator = 0.0
    var totalSteps: Long = 0
        private set

    init {
        require(stepSeconds > 0.0 && stepSeconds.isFinite())
        require(maxFrameDelta >= stepSeconds && maxFrameDelta.isFinite())
        require(maxStepsPerFrame > 0)
    }

    data class Tick(val steps: Int, val interpolationAlpha: Double, val acceptedDelta: Double, val droppedTime: Double)

    @Synchronized
    fun advance(frameDeltaSeconds: Double, onStep: (Double) -> Unit): Tick {
        require(frameDeltaSeconds >= 0.0 && frameDeltaSeconds.isFinite()) { "Frame delta must be finite and non-negative" }
        val accepted = frameDeltaSeconds.coerceAtMost(maxFrameDelta)
        var dropped = frameDeltaSeconds - accepted
        accumulator += accepted
        var steps = 0
        while (accumulator + 1e-12 >= stepSeconds && steps < maxStepsPerFrame) {
            onStep(stepSeconds)
            accumulator -= stepSeconds
            steps++
            totalSteps++
        }
        if (steps == maxStepsPerFrame && accumulator >= stepSeconds) {
            val retained = accumulator % stepSeconds
            dropped += accumulator - retained
            accumulator = retained
        }
        return Tick(steps, (accumulator / stepSeconds).coerceIn(0.0, 1.0), accepted, dropped)
    }

    @Synchronized fun reset() { accumulator = 0.0; totalSteps = 0 }
}
