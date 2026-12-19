package com.hindengine.editor

data class HMeshData(val positions:FloatArray,val indices:IntArray,val normals:FloatArray?=null,val uvs:FloatArray?=null){ init { require(positions.size%3==0); require(indices.all{it>=0 && it<positions.size/3}); require(normals==null || normals.size==positions.size); require(uvs==null || uvs.size/2==positions.size/3) }; val vertexCount get()=positions.size/3; val triangleCount get()=indices.size/3 }
object HMeshFactory { fun triangle()=HMeshData(floatArrayOf(0f,1f,0f,-1f,-1f,0f,1f,-1f,0f),intArrayOf(0,1,2)); fun plane(size:Float=1f):HMeshData { require(size>0); val h=size/2; return HMeshData(floatArrayOf(-h,0f,-h,h,0f,-h,h,0f,h,-h,0f,h),intArrayOf(0,2,1,0,3,2),floatArrayOf(0f,1f,0f,0f,1f,0f,0f,1f,0f,0f,1f,0f),floatArrayOf(0f,0f,1f,0f,1f,1f,0f,1f)) } }
