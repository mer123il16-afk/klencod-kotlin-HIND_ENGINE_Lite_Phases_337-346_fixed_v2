package com.hindengine.editor

data class HLight(val id:String,val type:Type,val color:HVec3=HVec3(1f,1f,1f),val intensity:Float=1f,val position:HVec3=HVec3(0f,0f,0f),val direction:HVec3=HVec3(0f,-1f,0f),val range:Float=10f,val enabled:Boolean=true){enum class Type{DIRECTIONAL,POINT,SPOT};init{require(id.isNotBlank());require(intensity>=0&&range>0)}}
class HLightRegistry {private val lights=linkedMapOf<String,HLight>();fun put(light:HLight){lights[light.id]=light};fun remove(id:String)=lights.remove(id)!=null;fun active()=lights.values.filter{it.enabled};fun totalEnergy()=active().sumOf{it.intensity.toDouble()}.toFloat()}
