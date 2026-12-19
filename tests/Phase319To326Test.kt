package com.hindengine.editor

import kotlin.math.abs

fun main() {
    var assertions = 0
    fun near(a: Float, b: Float) = abs(a-b) < 0.0005f
    val identity = HierarchyWorldTransforms.localMatrix(HLocalTransform())
    check(identity.indices.all { near(identity[it], floatArrayOf(1f,0f,0f,0f, 0f,1f,0f,0f, 0f,0f,1f,0f, 0f,0f,0f,1f)[it]) }); assertions++
    val translated = HWorldTransform(HierarchyWorldTransforms.localMatrix(HLocalTransform(position=HVec3(2f,3f,4f))))
    check(translated.transformPoint(HVec3.ZERO) == HVec3(2f,3f,4f)); assertions++
    val scaled = HWorldTransform(HierarchyWorldTransforms.localMatrix(HLocalTransform(scale=HVec3(2f,3f,4f))))
    check(scaled.transformPoint(HVec3(1f,1f,1f)) == HVec3(2f,3f,4f)); assertions++
    val rotated = HWorldTransform(HierarchyWorldTransforms.localMatrix(HLocalTransform(rotationDegrees=HVec3(0f,0f,90f))))
    val rp = rotated.transformPoint(HVec3(1f,0f,0f)); check(near(rp.x,0f) && near(rp.y,1f)); assertions++
    val nodes = listOf(SceneNodeLink("root"), SceneNodeLink("child","root"), SceneNodeLink("leaf","child"))
    val world = HierarchyWorldTransforms.resolve(nodes, mapOf("root" to HLocalTransform(position=HVec3(10f,0f,0f)), "child" to HLocalTransform(position=HVec3(2f,0f,0f)), "leaf" to HLocalTransform(position=HVec3(1f,0f,0f))))
    check(world.getValue("leaf").transformPoint(HVec3.ZERO) == HVec3(13f,0f,0f)); assertions++
    check(world.keys.toList() == listOf("root","child","leaf")); assertions++
    check(HierarchyWorldTransforms.resolve(listOf(SceneNodeLink("solo")), emptyMap()).getValue("solo").transformPoint(HVec3.ZERO) == HVec3.ZERO); assertions++
    var rejected = false
    try { HierarchyWorldTransforms.localMatrix(HLocalTransform(position=HVec3(Float.NaN,0f,0f))) } catch (_: IllegalArgumentException) { rejected=true }
    check(rejected); assertions++
    println("PASS: phases 319-326, $assertions hierarchy transform assertions")
}
