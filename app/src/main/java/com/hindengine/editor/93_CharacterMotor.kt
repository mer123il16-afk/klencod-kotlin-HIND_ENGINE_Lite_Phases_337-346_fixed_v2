package com.hindengine.editor

import kotlin.math.*
data class HCharacterState(var position:HVec3=HVec3(0f,0f,0f),var verticalVelocity:Float=0f,var grounded:Boolean=false)
data class HCharacterConfig(val speed:Float=5f,val jumpSpeed:Float=5f,val gravity:Float=18f,val groundY:Float=0f){init{require(speed>=0&&jumpSpeed>=0&&gravity>=0)}}
class HCharacterMotor(val config:HCharacterConfig=HCharacterConfig()){fun step(s:HCharacterState,inputX:Float,inputZ:Float,jump:Boolean,dt:Float){require(dt in 0f..0.1f);val len=sqrt(inputX*inputX+inputZ*inputZ).coerceAtLeast(1f);s.position=s.position+HVec3(inputX/len*config.speed*dt,0f,inputZ/len*config.speed*dt);if(jump&&s.grounded){s.verticalVelocity=config.jumpSpeed;s.grounded=false};s.verticalVelocity-=config.gravity*dt;s.position=s.position+HVec3(0f,s.verticalVelocity*dt,0f);if(s.position.y<=config.groundY){s.position=s.position.copy(y=config.groundY);s.verticalVelocity=0f;s.grounded=true}}}
