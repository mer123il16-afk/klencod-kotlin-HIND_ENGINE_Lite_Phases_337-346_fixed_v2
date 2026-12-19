package com.hindengine.editor

import kotlin.math.sqrt
data class SphereBounds(val x:Float,val y:Float,val z:Float,val radius:Float) { init { require(listOf(x,y,z,radius).all(Float::isFinite) && radius>=0f) }; fun intersects(other:SphereBounds):Boolean { val dx=x-other.x;val dy=y-other.y;val dz=z-other.z;val r=radius+other.radius;return dx*dx+dy*dy+dz*dz<=r*r }; fun distanceTo(px:Float,py:Float,pz:Float)=sqrt((x-px)*(x-px)+(y-py)*(y-py)+(z-pz)*(z-pz)) }
