package com.hindengine.editor

data class MeshSubmesh(val firstIndex: Int,val indexCount: Int,val materialSlot: Int=0) { init { require(firstIndex>=0 && indexCount>0 && indexCount%3==0 && materialSlot>=0) }; fun endExclusive()=firstIndex+indexCount }
object MeshSubmeshValidation { fun validate(parts: List<MeshSubmesh>, totalIndices: Int): Boolean { if(totalIndices<0) return false; val sorted=parts.sortedBy{it.firstIndex}; var end=0; for(p in sorted){ if(p.firstIndex<end || p.endExclusive()>totalIndices) return false; end=p.endExclusive() }; return true } }
