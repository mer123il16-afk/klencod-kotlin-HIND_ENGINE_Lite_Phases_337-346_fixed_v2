package com.hindengine.editor

data class HPhysicsMaterial(val friction:Float=0.6f,val restitution:Float=0f){init{require(friction>=0f);require(restitution in 0f..1f)};fun resolveNormalVelocity(vn:Float)=if(vn<0f)-restitution*vn else vn}
