package com.hindengine.editor

class HEventBus {private val listeners=hashMapOf<String,MutableList<(Any?)->Unit>>();fun subscribe(event:String,listener:(Any?)->Unit){listeners.getOrPut(event){mutableListOf()}.add(listener)};fun publish(event:String,payload:Any?=null){listeners[event]?.toList()?.forEach{it(payload)}};fun clear(event:String){listeners.remove(event)};fun clearAll(){listeners.clear()}}
