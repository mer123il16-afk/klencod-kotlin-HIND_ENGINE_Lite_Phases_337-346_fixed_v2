package com.hindengine.editor

import kotlin.math.*
object HMeshProcessing {
 /** Recomputes area-weighted vertex normals. */
 fun computeNormals(mesh:HMeshData):FloatArray {val n=FloatArray(mesh.positions.size);for(i in mesh.indices.indices step 3){val a=point(mesh,mesh.indices[i]);val b=point(mesh,mesh.indices[i+1]);val c=point(mesh,mesh.indices[i+2]);val v=(b-a).cross(c-a);for(k in 0..2){val id=mesh.indices[i+k]*3;n[id]+=v.x;n[id+1]+=v.y;n[id+2]+=v.z}};for(i in n.indices step 3){val l=sqrt(n[i]*n[i]+n[i+1]*n[i+1]+n[i+2]*n[i+2]);if(l>1e-8f){n[i]/=l;n[i+1]/=l;n[i+2]/=l}else n[i+1]=1f};return n}
 fun optimizeIndexOrder(mesh:HMeshData):IntArray { // stable triangle order by centroid depth proxy, useful for deterministic batching
  return mesh.indices.toList().chunked(3).sortedBy{tri->tri.map{mesh.positions[it*3+2]}.average()}.flatten().toIntArray()
 }
 private fun point(m:HMeshData,i:Int)=HVec3(m.positions[i*3],m.positions[i*3+1],m.positions[i*3+2])
}
