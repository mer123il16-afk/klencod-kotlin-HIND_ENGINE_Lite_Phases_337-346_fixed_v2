package com.hindengine.editor

data class Vec3f(val x:Float,val y:Float,val z:Float) { init { require(x.isFinite()&&y.isFinite()&&z.isFinite()) }; operator fun plus(o:Vec3f)=Vec3f(x+o.x,y+o.y,z+o.z); operator fun minus(o:Vec3f)=Vec3f(x-o.x,y-o.y,z-o.z); operator fun times(s:Float)=Vec3f(x*s,y*s,z*s) }
data class SceneTransform(val position:Vec3f=Vec3f(0f,0f,0f),val rotation:Vec3f=Vec3f(0f,0f,0f),val scale:Vec3f=Vec3f(1f,1f,1f)) { fun hasDegenerateScale()=kotlin.math.abs(scale.x)<1e-6f||kotlin.math.abs(scale.y)<1e-6f||kotlin.math.abs(scale.z)<1e-6f }
