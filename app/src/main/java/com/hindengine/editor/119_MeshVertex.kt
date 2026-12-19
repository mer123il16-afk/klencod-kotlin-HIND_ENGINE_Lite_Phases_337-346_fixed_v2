package com.hindengine.editor

data class MeshVertex(val px: Float, val py: Float, val pz: Float, val nx: Float = 0f, val ny: Float = 1f, val nz: Float = 0f, val u: Float = 0f, val v: Float = 0f) {
    init { require(listOf(px,py,pz,nx,ny,nz,u,v).all(Float::isFinite)) }
}
