package com.hindengine.editor

data class HBody(var position:HVec3,var velocity:HVec3=HVec3(0f,0f,0f),var force:HVec3=HVec3(0f,0f,0f),var mass:Float=1f,var useGravity:Boolean=true,var isKinematic:Boolean=false){init{require(mass>0)}}
object HPhysicsIntegrator { fun step(body:HBody,dt:Float,gravity:HVec3=HVec3(0f,-9.81f,0f)){require(dt>=0&&dt<=0.1f);if(body.isKinematic)return;val accel=body.force*(1f/body.mass)+(if(body.useGravity)gravity else HVec3(0f,0f,0f));body.velocity=body.velocity+accel*dt;body.position=body.position+body.velocity*dt;body.force=HVec3(0f,0f,0f)} }
