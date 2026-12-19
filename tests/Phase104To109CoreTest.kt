package com.hindengine.editor

import java.io.File
import java.nio.file.Files

object Phase104To109CoreTest {
    @JvmStatic fun main(args: Array<String>) {
        testModuleRegistry()
        testFixedClock()
        testResourceCache()
        testProjectAudit()
        testSceneAudit()
        testCommandHistory()
        println("PASS: 6 core integration tests")
    }

    private fun testModuleRegistry() {
        val registry = HindEngineModules.create()
        val result = registry.resolve()
        check(result.isValid && result.ordered.size == registry.size())
        val broken = EngineModuleRegistry().apply {
            register(EngineModuleDescriptor("core.alpha", "A", setOf("core.beta")))
            register(EngineModuleDescriptor("core.beta", "B", setOf("core.alpha")))
        }.resolve()
        check(!broken.isValid && broken.errors.any { it.contains("cycle", true) })
    }

    private fun testFixedClock() {
        val clock = FixedStepClock(stepSeconds = 0.01, maxFrameDelta = 0.2, maxStepsPerFrame = 5)
        var steps = 0
        val tick = clock.advance(0.1) { steps++ }
        check(steps == 5 && tick.steps == 5 && tick.droppedTime > 0.0)
        check(clock.totalSteps == 5L)
    }

    private fun testResourceCache() {
        val evicted = mutableListOf<String>()
        val cache = ResourceCache<String, String>(10, { it.length.toLong() }) { evicted += it }
        check(cache.put("a", "12345"))
        check(cache.acquire("a") == "12345" && cache.referenceCount("a") == 2)
        check(cache.put("b", "67890")) // a is referenced, b exactly fills budget
        cache.release("b")
        check(cache.put("c", "x")) // b is evicted; a remains referenced
        check(cache.get("a") == "12345")
        cache.release("a"); cache.release("a"); cache.release("c")
        cache.trimTo(0)
        check(cache.count() == 0 && cache.usedBytes == 0L && evicted.isNotEmpty())
    }

    private fun testProjectAudit() {
        val root = Files.createTempDirectory("hind-audit-").toFile()
        try {
            File(root, "scenes").mkdirs()
            File(root, "Assets/Models").mkdirs()
            File(root, "scenes/test.hscene").writeText("{}")
            File(root, "Assets/Models/test.glb").writeBytes(byteArrayOf(1, 2, 3))
            val report = ProjectAudit.scan(root)
            check(report.isHealthy && report.fileCount == 2 && report.scenes == 1 && report.models == 1)
        } finally { root.deleteRecursively() }
    }

    private fun testSceneAudit() {
        val issues = SceneIntegrityAudit.inspect(listOf(
            SceneObjectSnapshot("duplicate", listOf(0f, 0f, 0f), listOf(0f, 0f, 0f), listOf(1f, 1f, 1f), listOf("MeshRenderer")),
            SceneObjectSnapshot("duplicate", listOf(Float.NaN, 0f, 0f), listOf(0f, 0f, 0f), listOf(0f, 1f, 1f), listOf("Mystery"))
        ))
        check(issues.any { it.severity == Severity.ERROR })
        check(issues.any { it.message.contains("مكوّن غير معروف") })
    }

    private fun testCommandHistory() {
        val history = EngineCommandHistory<Int>(capacity = 2)
        history.record(1); history.record(2)
        check(history.undo(3) == 2)
        check(history.redo(2) == 3)
        check(history.undo(3) == 2)
        check(history.undo(2) == 1)
        check(history.undo(1) == null)
    }
}
