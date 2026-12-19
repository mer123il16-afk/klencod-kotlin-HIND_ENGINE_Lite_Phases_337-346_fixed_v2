package com.hindengine.editor

sealed class HRenderCommand {data class SetViewport(val x:Int,val y:Int,val width:Int,val height:Int):HRenderCommand(){init{require(width>0&&height>0)}};data class Clear(val rgba:Int):HRenderCommand();data class DrawMesh(val meshId:String,val materialId:String,val transform:HTransform,val sortDepth:Float=0f):HRenderCommand();data class SetCamera(val viewProjection:FloatArray):HRenderCommand(){init{require(viewProjection.size==16)}}}
