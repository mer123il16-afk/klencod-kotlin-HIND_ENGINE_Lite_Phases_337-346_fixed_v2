package com.hindengine.editor

import kotlin.math.*
data class Vec3(val x:Float,val y:Float,val z:Float) { operator fun plus(o:Vec3)=Vec3(x+o.x,y+o.y,z+o.z); operator fun minus(o:Vec3)=Vec3(x-o.x,y-o.y,z-o.z); operator fun times(s:Float)=Vec3(x*s,y*s,z*s); fun dot(o:Vec3)=x*o.x+y*o.y+z*o.z; fun length()=sqrt(dot(this)); fun normalized():Vec3 { val l=length().coerceAtLeast(1e-6f); return this*(1f/l) } }
data class CombatTarget(val id:String,val center:Vec3,val halfExtents:Vec3,var health:Float=100f,var alive:Boolean=true)
data class ShotResult(val targetId:String?,val damage:Float,val distance:Float)
object WeaponCombatSystem {
    /** Ray vs axis-aligned box slab test. */
    fun fire(origin:Vec3,direction:Vec3,maxDistance:Float,damage:Float,targets:List<CombatTarget>):ShotResult {
        require(maxDistance>0f && damage>=0f)
        val d=direction.normalized(); var best=maxDistance; var hit:CombatTarget?=null
        for(t in targets.filter{it.alive}) {
            val mn=t.center-t.halfExtents; val mx=t.center+t.halfExtents
            var near=0f; var far=maxDistance
            val os=floatArrayOf(origin.x,origin.y,origin.z); val ds=floatArrayOf(d.x,d.y,d.z); val lows=floatArrayOf(mn.x,mn.y,mn.z); val highs=floatArrayOf(mx.x,mx.y,mx.z)
            var valid=true
            for(i in 0..2) { if(abs(ds[i])<1e-7f) { if(os[i]<lows[i] || os[i]>highs[i]) valid=false } else { var a=(lows[i]-os[i])/ds[i]; var b=(highs[i]-os[i])/ds[i]; if(a>b){val q=a;a=b;b=q}; near=max(near,a); far=min(far,b); if(near>far) valid=false } }
            if(valid && near<best) {best=near;hit=t}
        }
        hit?.let{it.health=(it.health-damage).coerceAtLeast(0f);it.alive=it.health>0f}
        return ShotResult(hit?.id,if(hit!=null) damage else 0f,best)
    }
}
