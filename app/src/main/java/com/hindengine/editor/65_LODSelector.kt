package com.hindengine.editor

data class HLODLevel(val maxDistance:Float,val asset:String){init{require(maxDistance>0&&asset.isNotBlank())}}
class HLODSelector(levels:List<HLODLevel>){private val levels=levels.sortedBy{it.maxDistance};init{require(levels.isNotEmpty());require(this.levels.map{it.maxDistance}.distinct().size==this.levels.size)};fun select(distance:Float):String=levels.firstOrNull{distance<=it.maxDistance}?.asset?:levels.last().asset}
