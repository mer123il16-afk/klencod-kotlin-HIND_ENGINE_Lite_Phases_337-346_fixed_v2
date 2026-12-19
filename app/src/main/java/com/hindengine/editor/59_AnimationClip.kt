package com.hindengine.editor

data class HKeyframe(val time:Float,val value:Float){init{require(time>=0f&&time.isFinite()&&value.isFinite())}}
class HAnimationCurve(keys:List<HKeyframe>){val keys=keys.sortedBy{it.time};init{require(this.keys.isNotEmpty());require(this.keys.map{it.time}.distinct().size==this.keys.size)};fun sample(t:Float):Float{if(t<=keys.first().time)return keys.first().value;if(t>=keys.last().time)return keys.last().value;val i=keys.indexOfLast{it.time<=t};val a=keys[i];val b=keys[i+1];val u=(t-a.time)/(b.time-a.time);return a.value+(b.value-a.value)*u}}
data class HAnimationClip(val name:String,val duration:Float,val curves:Map<String,HAnimationCurve>){init{require(name.isNotBlank()&&duration>0f)};fun sample(property:String,time:Float)=curves[property]?.sample(time.coerceIn(0f,duration))}
