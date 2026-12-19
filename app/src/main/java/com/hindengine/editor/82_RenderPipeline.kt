package com.hindengine.editor

data class HRenderPass(val name:String,val enabled:Boolean=true)
class HRenderPipeline(passes:List<HRenderPass> = listOf(HRenderPass("clear"),HRenderPass("shadow"),HRenderPass("opaque"),HRenderPass("transparent"),HRenderPass("ui"))){private val passes=passes.toMutableList();init{require(passes.map{it.name}.toSet().size==passes.size)}
 fun setEnabled(name:String,enabled:Boolean){val i=passes.indexOfFirst{it.name==name};require(i>=0);passes[i]=passes[i].copy(enabled=enabled)}
 fun orderedPasses()=passes.filter{it.enabled}.toList()
 fun move(name:String,to:Int){require(to in passes.indices);val i=passes.indexOfFirst{it.name==name};require(i>=0);val v=passes.removeAt(i);passes.add(to,v)}
}
