package com.hindengine.editor

data class RenderItem(val id:String,val layer:RenderLayer,val depth:Float,val stateKey:String) { init { require(id.isNotBlank()&&depth.isFinite()) } }
object RenderSort { fun sort(items:List<RenderItem>)=items.sortedWith(compareBy<RenderItem>{it.layer.order}.thenBy{if(it.layer==RenderLayer.TRANSPARENT)-it.depth else it.stateKey}.thenBy{it.id}) }
