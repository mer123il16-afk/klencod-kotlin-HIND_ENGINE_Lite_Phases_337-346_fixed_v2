package com.hindengine.editor

data class UniformSlot(val name:String,val type:String,val location:Int) { init { require(name.matches(Regex("[A-Za-z_][A-Za-z0-9_]*"))&&type in setOf("float","vec2","vec3","vec4","mat4","sampler2D")&&location>=-1) } }
object UniformLayout { fun validate(slots:List<UniformSlot>)=slots.map{it.name}.distinct().size==slots.size && slots.map{it.location}.filter{it>=0}.distinct().size==slots.map{it.location}.filter{it>=0}.size }
