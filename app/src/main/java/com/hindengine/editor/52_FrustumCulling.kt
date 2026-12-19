package com.hindengine.editor

data class HPlane(val normal:HVec3,val distance:Float){ fun distanceTo(p:HVec3)=normal.dot(p)+distance }
class HFrustum(private val planes:List<HPlane>){ init { require(planes.size==6) }; fun contains(bounds:HBounds):Boolean { for(p in planes){val v=HVec3(if(p.normal.x>=0)bounds.max.x else bounds.min.x,if(p.normal.y>=0)bounds.max.y else bounds.min.y,if(p.normal.z>=0)bounds.max.z else bounds.min.z);if(p.distanceTo(v)<0)return false};return true } }
