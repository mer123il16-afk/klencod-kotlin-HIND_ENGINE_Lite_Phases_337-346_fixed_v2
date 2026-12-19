package com.hindengine.editor

import kotlin.math.*
enum class EnemyState { IDLE, PATROL, CHASE, ATTACK, SEARCH, DEAD }
data class EnemyAgent(val id:String,var position:Vec3,var state:EnemyState=EnemyState.PATROL,var health:Float=100f,var lastKnownTarget:Vec3?=null,var attackCooldown:Float=0f)
data class AiTuning(val sightRange:Float=18f,val attackRange:Float=2f,val moveSpeed:Float=2.8f,val damagePerSecond:Float=12f,val loseSightSeconds:Float=4f)
data class AiOutput(val agent:EnemyAgent,val move:Vec3,val damage:Float)
object EnemyAiSystem {
    fun update(agent:EnemyAgent,target:Vec3?,targetVisible:Boolean,dt:Float,t:AiTuning=AiTuning()):AiOutput {
        val step=dt.coerceIn(0f,0.1f); agent.attackCooldown=(agent.attackCooldown-step).coerceAtLeast(0f)
        if(agent.health<=0f){agent.state=EnemyState.DEAD;return AiOutput(agent,Vec3(0f,0f,0f),0f)}
        val distance=target?.let{(it-agent.position).length()} ?: Float.MAX_VALUE
        if(targetVisible && distance<=t.sightRange){agent.lastKnownTarget=target;agent.state=if(distance<=t.attackRange) EnemyState.ATTACK else EnemyState.CHASE}
        else if(agent.state==EnemyState.CHASE || agent.state==EnemyState.ATTACK) agent.state=EnemyState.SEARCH
        if(agent.state==EnemyState.ATTACK && target!=null && targetVisible && agent.attackCooldown<=0f){agent.attackCooldown=1f;return AiOutput(agent,Vec3(0f,0f,0f),t.damagePerSecond)}
        val destination=when(agent.state){EnemyState.CHASE->target;EnemyState.SEARCH->agent.lastKnownTarget;else->null}
        if(destination!=null){val delta=destination-agent.position;val len=delta.length();if(len>0.15f){val move=delta.normalized()*min(len,t.moveSpeed*step);agent.position=agent.position+move;return AiOutput(agent,move,0f)} else if(agent.state==EnemyState.SEARCH) agent.state=EnemyState.PATROL}
        return AiOutput(agent,Vec3(0f,0f,0f),0f)
    }
}
