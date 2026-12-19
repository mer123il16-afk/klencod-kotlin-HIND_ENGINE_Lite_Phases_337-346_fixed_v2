package com.hindengine.editor

/** Deterministic runtime lifecycle coordinator, independent from Android Activity callbacks. */
class HRuntimeLifecycle {enum class State{STOPPED,STARTING,RUNNING,PAUSED,STOPPING};var state=State.STOPPED;private set;private val listeners=mutableListOf<(State)->Unit>();fun observe(listener:(State)->Unit){listeners+=listener;listener(state)};private fun set(s:State){state=s;listeners.toList().forEach{it(s)}}
 fun start(){require(state==State.STOPPED);set(State.STARTING);set(State.RUNNING)};fun pause(){require(state==State.RUNNING);set(State.PAUSED)};fun resume(){require(state==State.PAUSED);set(State.RUNNING)};fun stop(){require(state==State.RUNNING||state==State.PAUSED||state==State.STARTING);set(State.STOPPING);set(State.STOPPED)}
}
