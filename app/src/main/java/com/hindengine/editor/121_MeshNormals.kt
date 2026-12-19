package com.hindengine.editor

import kotlin.math.sqrt
object MeshNormals {
    fun normalize(x: Float, y: Float, z: Float): FloatArray { val l=sqrt(x*x+y*y+z*z); return if(l < 1e-8f) floatArrayOf(0f,1f,0f) else floatArrayOf(x/l,y/l,z/l) }
    fun generate(vertices: List<MeshVertex>, indices: IntArray): List<MeshVertex> {
        require(indices.size % 3 == 0 && indices.all { it in vertices.indices })
        val sums=Array(vertices.size){FloatArray(3)}
        for(i in indices.indices step 3){ val a=vertices[indices[i]]; val b=vertices[indices[i+1]]; val c=vertices[indices[i+2]]; val ux=b.px-a.px; val uy=b.py-a.py; val uz=b.pz-a.pz; val vx=c.px-a.px; val vy=c.py-a.py; val vz=c.pz-a.pz; val n=floatArrayOf(uy*vz-uz*vy,uz*vx-ux*vz,ux*vy-uy*vx); for(k in 0..2) for(j in 0..2) sums[indices[k]][j]+=n[j] }
        return vertices.mapIndexed { i,v -> val n=normalize(sums[i][0],sums[i][1],sums[i][2]); v.copy(nx=n[0],ny=n[1],nz=n[2]) }
    }
}
