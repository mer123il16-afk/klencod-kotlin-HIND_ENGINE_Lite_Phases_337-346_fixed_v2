package com.hindengine.editor

data class MaterialDrawItem(val objectId:String,val materialId:String,val depth:Float,val blend:BlendMode) { init { require(objectId.isNotBlank()&&materialId.isNotBlank()&&depth.isFinite()) } }
object MaterialQueue { fun sort(items:List<MaterialDrawItem>)=items.sortedWith(compareBy<MaterialDrawItem>{MaterialBlend.sortBucket(it.blend)}.thenBy{if(MaterialBlend.isTransparent(it.blend))-it.depth else it.materialId.hashCode().toFloat()}) }
