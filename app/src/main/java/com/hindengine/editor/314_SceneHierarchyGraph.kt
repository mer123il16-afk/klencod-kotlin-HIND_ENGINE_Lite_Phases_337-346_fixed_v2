package com.hindengine.editor

/** Stable scene-node identity and parent graph operations. All IDs are project-local strings. */
data class SceneNodeLink(val id: String, val parentId: String? = null)
data class SceneGraphReport(val valid: Boolean, val errors: List<String>, val roots: List<String>)

object SceneHierarchyGraph {
    fun validate(nodes: List<SceneNodeLink>): SceneGraphReport {
        val errors = mutableListOf<String>()
        val counts = nodes.groupingBy { it.id }.eachCount()
        counts.filterValues { it > 1 }.keys.sorted().forEach { errors += "duplicate node id: $it" }
        val ids = nodes.map { it.id }.toSet()
        nodes.forEach { node ->
            if (node.id.isBlank()) errors += "blank node id"
            if (node.parentId == node.id) errors += "node cannot parent itself: ${node.id}"
            else if (node.parentId != null && node.parentId !in ids) errors += "missing parent ${node.parentId} for ${node.id}"
        }
        val parentById = nodes.distinctBy { it.id }.associate { it.id to it.parentId }
        val done = mutableSetOf<String>()
        val cyclic = mutableSetOf<String>()
        for (start in parentById.keys.sorted()) {
            val path = mutableListOf<String>()
            val at = mutableMapOf<String, Int>()
            var cursor: String? = start
            while (cursor != null && cursor in parentById && cursor !in done) {
                val previous = at[cursor]
                if (previous != null) {
                    cyclic += path.drop(previous)
                    break
                }
                at[cursor] = path.size
                path += cursor
                cursor = parentById[cursor]
            }
            done.addAll(path)
        }
        cyclic.sorted().forEach { errors += "parent cycle includes: $it" }
        val roots = nodes.filter { it.parentId == null }.map { it.id }.distinct().sorted()
        return SceneGraphReport(errors.isEmpty(), errors.distinct(), roots)
    }

    /** Reparent only when the resulting graph remains valid. */
    fun reparent(nodes: List<SceneNodeLink>, childId: String, newParentId: String?): List<SceneNodeLink> {
        require(nodes.count { it.id == childId } == 1) { "child must exist exactly once" }
        require(newParentId == null || nodes.count { it.id == newParentId } == 1) { "parent must exist exactly once" }
        val changed = nodes.map { if (it.id == childId) it.copy(parentId = newParentId) else it }
        val report = validate(changed)
        require(report.valid) { report.errors.joinToString("; ") }
        return changed
    }

    /** Removes a node and every descendant, preserving the input order of remaining nodes. */
    fun removeSubtree(nodes: List<SceneNodeLink>, rootId: String): List<SceneNodeLink> {
        require(nodes.count { it.id == rootId } == 1) { "root must exist exactly once" }
        val children = nodes.groupBy { it.parentId }
        val removed = linkedSetOf<String>()
        val pending = ArrayDeque<String>()
        pending.add(rootId)
        while (pending.isNotEmpty()) {
            val id = pending.removeFirst()
            if (removed.add(id)) children[id].orEmpty().forEach { pending.add(it.id) }
        }
        return nodes.filterNot { it.id in removed }
    }
}
