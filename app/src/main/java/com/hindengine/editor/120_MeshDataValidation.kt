package com.hindengine.editor

data class MeshData(val vertices: List<MeshVertex>, val indices: IntArray = IntArray(0))
object MeshDataValidation {
    fun validate(mesh: MeshData, maxVertices: Int = 500_000): List<String> {
        val e = mutableListOf<String>()
        if (mesh.vertices.isEmpty()) e += "mesh has no vertices"
        if (mesh.vertices.size > maxVertices) e += "vertex limit exceeded"
        if (mesh.indices.isNotEmpty() && mesh.indices.size % 3 != 0) e += "index count is not triangles"
        if (mesh.indices.any { it !in mesh.vertices.indices }) e += "index out of range"
        return e
    }
}
