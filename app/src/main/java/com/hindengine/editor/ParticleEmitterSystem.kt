package com.hindengine.editor

import kotlin.random.Random
data class Particle(var position:Vec3,var velocity:Vec3,var age:Float,val lifetime:Float)
class ParticleEmitterSystem(private val seed:Int=7,var rate:Float=12f,var lifetime:Float=1.5f,var speed:Float=2f,var maxParticles:Int=256){private val random=Random(seed);private val particles=mutableListOf<Particle>();private var carry=0f
    fun update(origin:Vec3,dt:Float):List<Particle>{val step=dt.coerceIn(0f,0.1f);carry+=rate.coerceAtLeast(0f)*step;val spawn=carry.toInt();carry-=spawn
        repeat(spawn.coerceAtMost(maxParticles-particles.size)){val vx=(random.nextFloat()-0.5f)*speed;val vz=(random.nextFloat()-0.5f)*speed;particles+=Particle(origin,Vec3(vx,random.nextFloat()*speed,vz),0f,lifetime.coerceAtLeast(0.05f))}
        val it=particles.iterator();while(it.hasNext()){val p=it.next();p.age+=step;p.position=p.position+p.velocity*step;p.velocity=p.velocity+Vec3(0f,-1.5f*step,0f);if(p.age>=p.lifetime)it.remove()};return particles.map{it.copy()}
    }
    fun clear(){particles.clear();carry=0f};fun count()=particles.size
}
