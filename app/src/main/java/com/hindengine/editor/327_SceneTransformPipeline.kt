package com.hindengine.editor

/**
 * Phases 327-336: reusable scene transform pipeline.
 * This is a core integration layer over SceneHierarchyGraph and HierarchyWorldTransforms.
 * It does not claim Android UI or renderer integration by itself.
 */
data class HSceneTransformNode(
    val id: String,
    val parentId: String? = null,
    val local: HLocalTransform = HLocalTransform()
)

data class HSceneTransformSnapshot(
    val nodes: List<HSceneTransformNode>,
    val world: Map<String, HWorldTransform>
) {
    fun worldPoint(nodeId: String, localPoint: HVec3 = HVec3.ZERO): HVec3 =
        (world[nodeId] ?: error("unknown scene node: $nodeId")).transformPoint(localPoint)
}

object SceneTransformPipeline {
    /** Phase 327: validate unique IDs and finite local transforms before evaluation. */
    fun validate(nodes: List<HSceneTransformNode>): SceneGraphReport {
        val graph = SceneHierarchyGraph.validate(nodes.map { SceneNodeLink(it.id, it.parentId) })
        val errors = graph.errors.toMutableList()
        nodes.forEach { node ->
            val t = node.local
            if (!t.position.isFinite() || !t.rotationDegrees.isFinite() || !t.scale.isFinite()) {
                errors += "non-finite local transform: ${node.id}"
            }
        }
        return SceneGraphReport(errors.isEmpty(), errors.distinct(), graph.roots)
    }

    /** Phase 328: evaluate local-to-world matrices in parent-before-child order. */
    fun evaluate(nodes: List<HSceneTransformNode>): HSceneTransformSnapshot {
        val report = validate(nodes)
        require(report.valid) { report.errors.joinToString("; ") }
        val links = nodes.map { SceneNodeLink(it.id, it.parentId) }
        val local = nodes.associate { it.id to it.local }
        val world = HierarchyWorldTransforms.resolve(links, local)
        return HSceneTransformSnapshot(nodes.toList(), world)
    }

    /** Phase 329: update one local transform without mutating the source snapshot. */
    fun withLocal(nodes: List<HSceneTransformNode>, id: String, transform: HLocalTransform): List<HSceneTransformNode> {
        require(nodes.count { it.id == id } == 1) { "node must exist exactly once" }
        require(transform.position.isFinite() && transform.rotationDegrees.isFinite() && transform.scale.isFinite())
        return nodes.map { if (it.id == id) it.copy(local = transform) else it }
    }

    /** Phase 330: safely reparent a node while preserving its local transform. */
    fun reparent(nodes: List<HSceneTransformNode>, childId: String, parentId: String?): List<HSceneTransformNode> {
        require(nodes.count { it.id == childId } == 1) { "child must exist exactly once" }
        require(parentId == null || nodes.count { it.id == parentId } == 1) { "parent must exist exactly once" }
        val changed = nodes.map { if (it.id == childId) it.copy(parentId = parentId) else it }
        val report = validate(changed)
        require(report.valid) { report.errors.joinToString("; ") }
        return changed
    }

    /** Phase 331: return the world-space origin of a node. */
    fun worldPosition(snapshot: HSceneTransformSnapshot, id: String): HVec3 = snapshot.worldPoint(id)

    /** Phase 332: transform a local-space point into world space. */
    fun localToWorld(snapshot: HSceneTransformSnapshot, id: String, point: HVec3): HVec3 =
        snapshot.worldPoint(id, point)

    /** Phase 333: calculate a world-space AABB from all eight local-space corners. */
    fun worldAabb(snapshot: HSceneTransformSnapshot, id: String, min: HVec3, max: HVec3): Pair<HVec3, HVec3> {
        require(min.isFinite() && max.isFinite())
        require(min.x <= max.x && min.y <= max.y && min.z <= max.z) { "invalid local bounds" }
        val corners = listOf(
            HVec3(min.x,min.y,min.z), HVec3(max.x,min.y,min.z), HVec3(min.x,max.y,min.z), HVec3(max.x,max.y,min.z),
            HVec3(min.x,min.y,max.z), HVec3(max.x,min.y,max.z), HVec3(min.x,max.y,max.z), HVec3(max.x,max.y,max.z)
        ).map { localToWorld(snapshot, id, it) }
        return HVec3(corners.minOf { it.x }, corners.minOf { it.y }, corners.minOf { it.z }) to
            HVec3(corners.maxOf { it.x }, corners.maxOf { it.y }, corners.maxOf { it.z })
    }

    /** Phase 334: remove a node and all descendants, using the validated graph utility. */
    fun removeSubtree(nodes: List<HSceneTransformNode>, rootId: String): List<HSceneTransformNode> {
        val remaining = SceneHierarchyGraph.removeSubtree(nodes.map { SceneNodeLink(it.id, it.parentId) }, rootId)
        val ids = remaining.map { it.id }.toSet()
        return nodes.filter { it.id in ids }
    }

    /** Phase 335: stable parent-before-child ordering for deterministic evaluation and serialization. */
    fun parentFirstOrder(nodes: List<HSceneTransformNode>): List<String> {
        val report = validate(nodes)
        require(report.valid) { report.errors.joinToString("; ") }
        val byId = nodes.associateBy { it.id }
        val result = mutableListOf<String>()
        val visited = mutableSetOf<String>()
        fun visit(id: String) {
            if (!visited.add(id)) return
            byId.getValue(id).parentId?.let(::visit)
            result += id
        }
        nodes.forEach { visit(it.id) }
        return result
    }

    /** Phase 336: compare snapshots with an epsilon for deterministic regression tests. */
    fun approximatelyEquals(a: HWorldTransform, b: HWorldTransform, epsilon: Float = 1e-5f): Boolean {
        require(epsilon >= 0f && epsilon.isFinite())
        return a.matrix.indices.all { kotlin.math.abs(a.matrix[it] - b.matrix[it]) <= epsilon }
    }
}
