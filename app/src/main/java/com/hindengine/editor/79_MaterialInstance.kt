package com.hindengine.editor

data class HMaterialInstance(val base:HMaterial,val colorMultiplier:Int=0xFFFFFFFF.toInt(),val roughnessOverride:Float?=null,val metallicOverride:Float?=null,val textureIds:Map<String,String> = emptyMap()){
 init{require(roughnessOverride==null||roughnessOverride in 0.04f..1f);require(metallicOverride==null||metallicOverride in 0f..1f)}
 val roughness get()=roughnessOverride?:base.roughness
 val metallic get()=metallicOverride?:base.metallic
 fun withTexture(slot:String,assetId:String)=copy(textureIds=textureIds+(slot to assetId))
}
