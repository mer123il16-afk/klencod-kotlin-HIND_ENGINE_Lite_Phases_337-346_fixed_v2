package com.hindengine.editor

class HAnimationStateMachine(initial:String){var current:String=initial;private val transitions=hashMapOf<Pair<String,String>,String>();fun addTransition(from:String,event:String,to:String){require(from.isNotBlank()&&event.isNotBlank()&&to.isNotBlank());transitions[from to event]=to};fun trigger(event:String):Boolean{val next=transitions[current to event]?:return false;current=next;return true}}
