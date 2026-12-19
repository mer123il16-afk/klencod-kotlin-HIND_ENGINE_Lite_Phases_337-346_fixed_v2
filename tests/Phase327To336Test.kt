package com.hindengine.editor

import kotlin.math.abs

fun main() {
    var checks = 0
    fun checkPoint(actual: HVec3, expected: HVec3) {
        check(abs(actual.x-expected.x) < 1e-4f && abs(actual.y-expected.y) < 1e-4f && abs(actual.z-expected.z) < 1e-4f)
        checks++
    }
    val nodes = listOf(
        HSceneTransformNode("root", local=HLocalTransform(position=HVec3(10f,0f,0f))),
        HSceneTransformNode("child", "root", HLocalTransform(position=HVec3(2f,0f,0f))),
        HSceneTransformNode("leaf", "child", HLocalTransform(position=HVec3(1f,0f,0f)))
    )
    check(SceneTransformPipeline.validate(nodes).valid); checks++
    val snapshot = SceneTransformPipeline.evaluate(nodes)
    checkPoint(SceneTransformPipeline.worldPosition(snapshot,"leaf"), HVec3(13f,0f,0f))
    checkPoint(SceneTransformPipeline.localToWorld(snapshot,"child",HVec3(2f,0f,0f)), HVec3(14f,0f,0f))
    check(SceneTransformPipeline.parentFirstOrder(nodes) == listOf("root","child","leaf")); checks++
    val updated = SceneTransformPipeline.withLocal(nodes,"root",HLocalTransform(position=HVec3(20f,0f,0f)))
    checkPoint(SceneTransformPipeline.worldPosition(SceneTransformPipeline.evaluate(updated),"leaf"),HVec3(23f,0f,0f))
    val detached = SceneTransformPipeline.reparent(nodes,"leaf",null)
    checkPoint(SceneTransformPipeline.worldPosition(SceneTransformPipeline.evaluate(detached),"leaf"),HVec3(1f,0f,0f))
    var cycleRejected = false
    try { SceneTransformPipeline.reparent(nodes,"root","leaf") } catch (_: IllegalArgumentException) { cycleRejected=true }
    check(cycleRejected); checks++
    val bounds = SceneTransformPipeline.worldAabb(snapshot,"child",HVec3(-1f,-1f,-1f),HVec3(1f,1f,1f))
    checkPoint(bounds.first,HVec3(11f,-1f,-1f)); checkPoint(bounds.second,HVec3(13f,1f,1f))
    check(SceneTransformPipeline.removeSubtree(nodes,"child").map { it.id } == listOf("root")); checks++
    check(SceneTransformPipeline.approximatelyEquals(snapshot.world.getValue("leaf"),snapshot.world.getValue("leaf"))); checks++
    val invalid = nodes + HSceneTransformNode("bad", local=HLocalTransform(position=HVec3(Float.NaN,0f,0f)))
    check(!SceneTransformPipeline.validate(invalid).valid); checks++
    println("PASS: phases 327-336, $checks assertions")
}
