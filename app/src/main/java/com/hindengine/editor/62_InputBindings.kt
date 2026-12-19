package com.hindengine.editor

class HInputBindings {private val map=hashMapOf<String,MutableSet<String>>();fun bind(action:String,control:String){require(action.isNotBlank()&&control.isNotBlank());map.getOrPut(action){mutableSetOf()}.add(control)};fun unbind(action:String,control:String)=map[action]?.remove(control)?:false;fun actionsFor(control:String)=map.filterValues{control in it}.keys;fun controls(action:String)=map[action]?.toSet()?:emptySet()}
