package com.hindengine.editor

data class ComponentField(val name:String,val type:String,val required:Boolean=false) { init { require(name.isNotBlank()&&type in setOf("bool","int","float","string","vec2","vec3","color")) } }
data class ComponentSchema(val type:String,val version:Int,val fields:List<ComponentField>) { init { require(type.isNotBlank()&&version>0&&fields.map{it.name}.distinct().size==fields.size) } }
