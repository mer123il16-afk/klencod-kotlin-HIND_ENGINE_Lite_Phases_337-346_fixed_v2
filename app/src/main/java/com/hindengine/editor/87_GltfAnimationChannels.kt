package com.hindengine.editor

import kotlin.math.*
data class HAnimationKey(val time:Float,val value:FloatArray){init{require(time>=0&&time.isFinite());require(value.isNotEmpty()&&value.all{it.isFinite()})}}
class HAnimationChannel(val targetNode:Int,val path:String,keys:List<HAnimationKey>){val keys=keys.sortedBy{it.time};init{require(targetNode>=0);require(path in setOf("translation","rotation","scale","weights"));require(this.keys.isNotEmpty());require(this.keys.map{it.value.size}.toSet().size==1);require(this.keys.zipWithNext().all{it.first.time<it.second.time})}
 fun sample(t:Float):FloatArray {if(t<=keys.first().time)return keys.first().value.copyOf();if(t>=keys.last().time)return keys.last().value.copyOf();val i=keys.indexOfLast{it.time<=t};val a=keys[i];val b=keys[i+1];val f=((t-a.time)/(b.time-a.time)).coerceIn(0f,1f);return FloatArray(a.value.size){a.value[it]+(b.value[it]-a.value[it])*f}}
}
