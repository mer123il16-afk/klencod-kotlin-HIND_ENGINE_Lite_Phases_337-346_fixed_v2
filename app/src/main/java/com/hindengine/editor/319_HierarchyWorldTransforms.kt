package com.hindengine.editor

import kotlin.math.cos
import kotlin.math.sin

// Uses shared HVec3 defined in 45_Math3D.kt

data class HLocalTransform(
    val position: HVec3 = HVec3.ZERO,
    /** Euler angles in degrees, applied X then Y then Z. */
    val rotationDegrees: HVec3 = HVec3.ZERO,
    val scale: HVec3 = HVec3.ONE
)

data class HWorldTransform(val matrix: FloatArray) {
    init { require(matrix.size == 16 && matrix.all { it.isFinite() }) }
    fun transformPoint(point: HVec3): HVec3 {
        require(point.isFinite())
        val m = matrix
        val x = m[0]*point.x + m[4]*point.y + m[8]*point.z + m[12]
        val y = m[1]*point.x + m[5]*point.y + m[9]*point.z + m[13]
        val z = m[2]*point.x + m[6]*point.y + m[10]*point.z + m[14]
        val w = m[3]*point.x + m[7]*point.y + m[11]*point.z + m[15]
        require(w.isFinite() && kotlin.math.abs(w) > 1e-7f) { "invalid homogeneous coordinate" }
        return HVec3(x/w, y/w, z/w)
    }
}

object HierarchyWorldTransforms {
    fun localMatrix(t: HLocalTransform): FloatArray {
        require(t.position.isFinite() && t.rotationDegrees.isFinite() && t.scale.isFinite()) { "transform contains NaN or infinity" }
        val x = Math.toRadians(t.rotationDegrees.x.toDouble()).toFloat()
        val y = Math.toRadians(t.rotationDegrees.y.toDouble()).toFloat()
        val z = Math.toRadians(t.rotationDegrees.z.toDouble()).toFloat()
        val cx=cos(x); val sx=sin(x); val cy=cos(y); val sy=sin(y); val cz=cos(z); val sz=sin(z)
        // Column-major matrix: T * Rz * Ry * Rx * S.
        val r00=cz*cy; val r01=cz*sy*sx-sz*cx; val r02=cz*sy*cx+sz*sx
        val r10=sz*cy; val r11=sz*sy*sx+cz*cx; val r12=sz*sy*cx-cz*sx
        val r20=-sy;   val r21=cy*sx;             val r22=cy*cx
        return floatArrayOf(
            r00*t.scale.x, r10*t.scale.x, r20*t.scale.x, 0f,
            r01*t.scale.y, r11*t.scale.y, r21*t.scale.y, 0f,
            r02*t.scale.z, r12*t.scale.z, r22*t.scale.z, 0f,
            t.position.x, t.position.y, t.position.z, 1f
        ).also { require(it.all(Float::isFinite)) { "transform matrix overflow" } }
    }

    fun multiply(a: FloatArray, b: FloatArray): FloatArray {
        require(a.size == 16 && b.size == 16 && a.all(Float::isFinite) && b.all(Float::isFinite))
        val out = FloatArray(16)
        for (column in 0..3) for (row in 0..3) {
            var sum = 0f
            for (k in 0..3) sum += a[k*4+row] * b[column*4+k]
            out[column*4+row] = sum
        }
        require(out.all(Float::isFinite)) { "world transform overflow" }
        return out
    }

    /** Resolve local transforms into world transforms; missing local entries use identity. */
    fun resolve(nodes: List<SceneNodeLink>, local: Map<String, HLocalTransform>): Map<String, HWorldTransform> {
        val report = SceneHierarchyGraph.validate(nodes)
        require(report.valid) { report.errors.joinToString("; ") }
        val byId = nodes.associateBy { it.id }
        val result = linkedMapOf<String, HWorldTransform>()
        val visiting = mutableSetOf<String>()
        fun visit(id: String): HWorldTransform {
            result[id]?.let { return it }
            require(visiting.add(id)) { "cycle while resolving $id" }
            val node = byId.getValue(id)
            val own = localMatrix(local[id] ?: HLocalTransform())
            val world = node.parentId?.let { multiply(visit(it).matrix, own) } ?: own
            visiting.remove(id)
            return HWorldTransform(world).also { result[id] = it }
        }
        nodes.forEach { visit(it.id) }
        return result
    }
}
