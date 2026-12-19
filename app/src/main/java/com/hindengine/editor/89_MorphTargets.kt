package com.hindengine.editor

data class HMorphTarget(val name:String,val positionDeltas:FloatArray,val normalDeltas:FloatArray?=null){init{require(name.isNotBlank());require(positionDeltas.size%3==0);require(normalDeltas==null||normalDeltas.size==positionDeltas.size)}}
object HMorphBlender {fun apply(base:FloatArray,targets:List<HMorphTarget>,weights:FloatArray):FloatArray {require(base.size%3==0);require(targets.size==weights.size);require(targets.all{it.positionDeltas.size==base.size});val out=base.copyOf();targets.forEachIndexed{i,t->val w=weights[i].coerceIn(-1f,1f);for(k in out.indices)out[k]+=t.positionDeltas[k]*w};return out}}
