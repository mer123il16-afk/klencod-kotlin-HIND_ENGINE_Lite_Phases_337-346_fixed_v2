package com.hindengine.editor

import kotlin.math.*
data class RayHit(val id:String,val distance:Float,val point:Vec3)
object RaycastSystem {
    fun cast(origin:Vec3,direction:Vec3,maximum:Float,targets:List<CombatTarget>):RayHit? {
        val d=direction.normalized();var best=maximum;var result:RayHit?=null
        for(t in targets){val mn=t.center-t.halfExtents;val mx=t.center+t.halfExtents;var lo=0f;var hi=maximum;val o=floatArrayOf(origin.x,origin.y,origin.z);val v=floatArrayOf(d.x,d.y,d.z);val a=floatArrayOf(mn.x,mn.y,mn.z);val b=floatArrayOf(mx.x,mx.y,mx.z);var ok=true
            for(i in 0..2){if(abs(v[i])<1e-7f){if(o[i]<a[i]||o[i]>b[i])ok=false}else{var x=(a[i]-o[i])/v[i];var y=(b[i]-o[i])/v[i];if(x>y){val q=x;x=y;y=q};lo=max(lo,x);hi=min(hi,y);if(lo>hi)ok=false}}
            if(ok&&lo<best){best=lo;result=RayHit(t.id,lo,origin+d*lo)}
        };return result
    }
}
