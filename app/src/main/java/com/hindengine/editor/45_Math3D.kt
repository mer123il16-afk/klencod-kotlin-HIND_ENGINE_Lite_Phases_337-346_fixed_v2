package com.hindengine.editor

import kotlin.math.*
data class HVec3(val x:Float,val y:Float,val z:Float){
    operator fun plus(b:HVec3)=HVec3(x+b.x,y+b.y,z+b.z)
    operator fun minus(b:HVec3)=HVec3(x-b.x,y-b.y,z-b.z)
    operator fun times(s:Float)=HVec3(x*s,y*s,z*s)
    fun dot(b:HVec3)=x*b.x+y*b.y+z*b.z
    fun cross(b:HVec3)=HVec3(y*b.z-z*b.y,z*b.x-x*b.z,x*b.y-y*b.x)
    fun length()=sqrt(dot(this))
    fun normalized():HVec3 { val l=length(); return if(l<1e-7f) HVec3(0f,0f,0f) else this*(1f/l) }
    fun isFinite()=x.isFinite()&&y.isFinite()&&z.isFinite()
    companion object { val ZERO=HVec3(0f,0f,0f); val ONE=HVec3(1f,1f,1f) }
}
data class HRay(val origin:HVec3,val direction:HVec3){ fun at(t:Float)=origin+direction*t }
object HMath3D { fun clamp(v:Float,a:Float,b:Float)=v.coerceIn(a,b); fun lerp(a:Float,b:Float,t:Float)=a+(b-a)*t.coerceIn(0f,1f); fun smoothStep(t:Float):Float { val x=t.coerceIn(0f,1f); return x*x*(3f-2f*x) }; fun reflect(v:HVec3,n:HVec3)=v-n*(2f*v.dot(n)) }
