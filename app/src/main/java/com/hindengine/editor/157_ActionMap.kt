package com.hindengine.editor

data class ActionBinding(val action:String,val device:String,val control:String) { init { require(action.isNotBlank()&&device in setOf("keyboard","mouse","touch","gamepad")&&control.isNotBlank()) } }
object ActionMap { fun validate(bindings:List<ActionBinding>)=bindings.groupBy{it.device to it.control}.filterValues{it.map(ActionBinding::action).distinct().size>1}.keys.map{"conflict:${it.first}:${it.second}"} }
