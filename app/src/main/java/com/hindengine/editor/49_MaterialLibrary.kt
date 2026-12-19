package com.hindengine.editor

data class HMaterial(val name:String,val baseColor:Int=0xFFFFFFFF.toInt(),val metallic:Float=0f,val roughness:Float=0.8f,val emissive:Int=0){ init { require(name.isNotBlank()); require(metallic in 0f..1f); require(roughness in 0.04f..1f) } }
class HMaterialLibrary { private val items=linkedMapOf<String,HMaterial>(); fun put(m:HMaterial){items[m.name]=m}; fun get(name:String)=items[name]; fun remove(name:String)=items.remove(name)!=null; fun all()=items.values.toList() }
