package com.hindengine.editor

data class MaterialFactors(val baseColor:FloatArray=floatArrayOf(1f,1f,1f,1f),val metallic:Float=0f,val roughness:Float=1f,val emissive:FloatArray=floatArrayOf(0f,0f,0f)) { init { require(baseColor.size==4&&emissive.size==3); require((baseColor+emissive).all{it.isFinite()&&it in 0f..1f}); require(metallic in 0f..1f&&roughness in 0.04f..1f) } }
