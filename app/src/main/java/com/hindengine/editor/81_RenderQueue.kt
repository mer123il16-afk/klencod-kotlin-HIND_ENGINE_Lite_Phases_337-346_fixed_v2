package com.hindengine.editor

class HRenderQueue {private val opaque=mutableListOf<HRenderCommand.DrawMesh>();private val transparent=mutableListOf<HRenderCommand.DrawMesh>()
 fun submit(command:HRenderCommand.DrawMesh,isTransparent:Boolean=false){(if(isTransparent)transparent else opaque).add(command)}
 fun drain():List<HRenderCommand.DrawMesh>{val result=opaque.sortedWith(compareBy<HRenderCommand.DrawMesh>{it.materialId}.thenBy{it.meshId})+transparent.sortedByDescending{it.sortDepth};opaque.clear();transparent.clear();return result}
 fun clear(){opaque.clear();transparent.clear()};val size get()=opaque.size+transparent.size
}
