package com.hindengine.editor

data class HBone(val name:String,val parent:Int=-1,val bindPose:HTransform=HTransform())
class HSkeleton(val bones:List<HBone>){init{require(bones.isNotEmpty());require(bones.indices.all{i->bones[i].parent in -1 until i});require(bones.map{it.name}.toSet().size==bones.size)};fun index(name:String)=bones.indexOfFirst{it.name==name}}
