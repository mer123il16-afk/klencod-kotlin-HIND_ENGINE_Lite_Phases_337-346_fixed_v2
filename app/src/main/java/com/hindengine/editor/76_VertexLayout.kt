package com.hindengine.editor

data class HVertexAttribute(val name:String,val components:Int,val offsetBytes:Int,val normalized:Boolean=false){init{require(name.isNotBlank());require(components in 1..4);require(offsetBytes>=0)}}
data class HVertexLayout(val strideBytes:Int,val attributes:List<HVertexAttribute>){init{require(strideBytes>0);require(attributes.map{it.name}.toSet().size==attributes.size);require(attributes.all{it.offsetBytes+it.components*4<=strideBytes})}
 fun attribute(name:String)=attributes.firstOrNull{it.name==name}
 companion object {fun standardPositionNormalUv()=HVertexLayout(32,listOf(HVertexAttribute("POSITION",3,0),HVertexAttribute("NORMAL",3,12),HVertexAttribute("TEXCOORD_0",2,24)))}}
