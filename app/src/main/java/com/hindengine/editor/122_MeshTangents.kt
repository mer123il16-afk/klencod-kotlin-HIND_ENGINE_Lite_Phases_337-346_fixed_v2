package com.hindengine.editor

import kotlin.math.sqrt
object MeshTangents {
    fun fromNormal(normal: FloatArray): FloatArray { require(normal.size>=3); val ax=if(kotlin.math.abs(normal[1])<0.9f) floatArrayOf(0f,1f,0f) else floatArrayOf(1f,0f,0f); val x=normal[1]*ax[2]-normal[2]*ax[1]; val y=normal[2]*ax[0]-normal[0]*ax[2]; val z=normal[0]*ax[1]-normal[1]*ax[0]; val l=sqrt(x*x+y*y+z*z).coerceAtLeast(1e-8f); return floatArrayOf(x/l,y/l,z/l,1f) }
}
