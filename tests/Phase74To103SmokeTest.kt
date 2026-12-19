package com.hindengine.editor

/** Run from an Android/JVM test harness after compiling the engine sources. */
object Phase74To103SmokeTest {
    fun runAll() {
        val shader = HShaderSource("basic", "void main() {}", "void main() {}")
        check(HShaderValidator.validate(shader).isEmpty())
        val mesh = HMeshFactory.plane(2f)
        check(HMeshProcessing.computeNormals(mesh).size == mesh.positions.size)
        check(HVertexLayout.standardPositionNormalUv().strideBytes == 32)
        val queue = HRenderQueue()
        queue.submit(HRenderCommand.DrawMesh("m", "mat", HTransform()))
        check(queue.drain().size == 1 && queue.size == 0)
        val lights = HLightRegistry(); lights.put(HLight("sun", HLight.Type.DIRECTIONAL, intensity = 2f))
        check(lights.totalEnergy() == 2f)
        check(HShadowSettings(mapSize = 512, cascades = 2).estimatedBytes() == 2_097_152L)
        val graph = HGltfNodeGraph(listOf(HGltfNode(0, "root", listOf(1)), HGltfNode(1, "child", emptyList())))
        check(graph.depthFirst().size == 2)
        val channel = HAnimationChannel(0, "translation", listOf(HAnimationKey(0f, floatArrayOf(0f)), HAnimationKey(1f, floatArrayOf(10f))))
        check(kotlin.math.abs(channel.sample(.5f)[0] - 5f) < .001f)
        check(HMorphBlender.apply(floatArrayOf(0f, 0f, 0f), listOf(HMorphTarget("smile", floatArrayOf(1f, 0f, 0f))), floatArrayOf(.5f))[0] == .5f)
        val boxA = HAabb(HVec3(0f,0f,0f), HVec3(1f,1f,1f)); val boxB = HAabb(HVec3(.5f,.5f,.5f), HVec3(2f,2f,2f))
        check(boxA.overlaps(boxB))
        check(HTriangleRaycast.hit(HRay(HVec3(0f,0f,1f), HVec3(0f,0f,-1f)), HVec3(-1f,-1f,0f), HVec3(1f,-1f,0f), HVec3(0f,1f,0f)) != null)
        val nav = HNavGrid(5, 5, setOf(HGridCell(2, 2))); check(nav.findPath(HGridCell(0,0), HGridCell(4,4)).isNotEmpty())
        val terrain = HTerrainMeshBuilder.build(3, 3, FloatArray(9)); check(terrain.vertexCount == 9 && terrain.triangleCount == 8)
        val deps = HAssetDependencyGraph(); deps.setDependencies("scene", setOf("mesh")); check(deps.dependents("mesh").contains("scene")); check(deps.validateCycles().isEmpty())
        val reload = HAssetHotReload(); check(reload.scan(mapOf("a" to "1")) == listOf("a")); check(reload.scan(mapOf("a" to "1")).isEmpty()); check(reload.scan(mapOf("a" to "2")) == listOf("a"))
        val prefab = HPrefabLibrary(); prefab.save("crate", HPrefabEntity("p", "Crate")); check(prefab.instantiate("crate", "new").id == "new")
        check(HBuildValidator.validate(HBuildInput("com.hind.game", 1, 26, 34, 1)).isEmpty())
        val profile = HAndroidBuildProfile("com.hind.game", 1, "1.0"); check(profile.gradleSnippet().contains("com.hind.game"))
        val lifecycle = HRuntimeLifecycle(); lifecycle.start(); lifecycle.pause(); lifecycle.resume(); lifecycle.stop(); check(lifecycle.state == HRuntimeLifecycle.State.STOPPED)
    }
}
