package com.hindengine.editor

data class HAabb(val min:HVec3,val max:HVec3){init{require(min.x<=max.x&&min.y<=max.y&&min.z<=max.z)}
 fun overlaps(b:HAabb)=min.x<=b.max.x&&max.x>=b.min.x&&min.y<=b.max.y&&max.y>=b.min.y&&min.z<=b.max.z&&max.z>=b.min.z
 fun penetration(b:HAabb):HVec3?{if(!overlaps(b))return null;return HVec3(minOf(max.x-b.min.x,b.max.x-min.x),minOf(max.y-b.min.y,b.max.y-min.y),minOf(max.z-b.min.z,b.max.z-min.z))}
 fun expanded(v:Float)=HAabb(HVec3(min.x-v,min.y-v,min.z-v),HVec3(max.x+v,max.y+v,max.z+v))
}
