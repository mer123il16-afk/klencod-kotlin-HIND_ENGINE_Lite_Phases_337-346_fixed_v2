package com.hindengine.editor

data class RenderState(val depthTest:Boolean=true,val depthWrite:Boolean=true,val cullFace:Boolean=true,val blend:BlendMode=BlendMode.OPAQUE,val wireframe:Boolean=false) { fun compatibleWith(other:RenderState)=this==other }
