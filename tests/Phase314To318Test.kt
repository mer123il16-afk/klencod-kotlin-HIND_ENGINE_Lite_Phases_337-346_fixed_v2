package com.hindengine.editor

fun main() {
    var assertions = 0
    val base = listOf(SceneNodeLink("root"), SceneNodeLink("arm", "root"), SceneNodeLink("hand", "arm"), SceneNodeLink("camera"))
    val valid = SceneHierarchyGraph.validate(base)
    check(valid.valid && valid.roots == listOf("camera", "root")); assertions++
    check(!SceneHierarchyGraph.validate(base + SceneNodeLink("arm")).valid); assertions++
    check(!SceneHierarchyGraph.validate(base + SceneNodeLink("ghost", "missing")).valid); assertions++
    check(!SceneHierarchyGraph.validate(listOf(SceneNodeLink("a", "b"), SceneNodeLink("b", "a"))).valid); assertions++
    check(SceneHierarchyGraph.reparent(base, "hand", "root").single { it.id == "hand" }.parentId == "root"); assertions++
    var rejected = false
    try { SceneHierarchyGraph.reparent(base, "root", "hand") } catch (_: IllegalArgumentException) { rejected = true }
    check(rejected); assertions++
    check(SceneHierarchyGraph.removeSubtree(base, "arm").map { it.id } == listOf("root", "camera")); assertions++
    check(SceneHierarchyGraph.removeSubtree(base, "root").map { it.id } == listOf("camera")); assertions++
    println("PASS: phases 314-318, $assertions scene hierarchy assertions")
}
