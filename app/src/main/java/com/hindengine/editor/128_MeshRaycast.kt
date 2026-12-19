package com.hindengine.editor

object MeshRaycast {
    fun triangle(origin:FloatArray,dir:FloatArray,a:FloatArray,b:FloatArray,c:FloatArray):Float? { require(listOf(origin,dir,a,b,c).all{it.size>=3}); val e1=FloatArray(3){b[it]-a[it]}; val e2=FloatArray(3){c[it]-a[it]}; val p=floatArrayOf(dir[1]*e2[2]-dir[2]*e2[1],dir[2]*e2[0]-dir[0]*e2[2],dir[0]*e2[1]-dir[1]*e2[0]); val det=e1[0]*p[0]+e1[1]*p[1]+e1[2]*p[2]; if(kotlin.math.abs(det)<1e-7f)return null; val inv=1f/det; val t=FloatArray(3){origin[it]-a[it]}; val u=(t[0]*p[0]+t[1]*p[1]+t[2]*p[2])*inv; if(u !in 0f..1f)return null; val q=floatArrayOf(t[1]*e1[2]-t[2]*e1[1],t[2]*e1[0]-t[0]*e1[2],t[0]*e1[1]-t[1]*e1[0]); val v=(dir[0]*q[0]+dir[1]*q[1]+dir[2]*q[2])*inv; if(v<0f||u+v>1f)return null; val hit=(e2[0]*q[0]+e2[1]*q[1]+e2[2]*q[2])*inv; return hit.takeIf{it>=0f} }
}
