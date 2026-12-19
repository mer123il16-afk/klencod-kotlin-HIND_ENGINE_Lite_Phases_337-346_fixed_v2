package com.hindengine.editor

data class HGltfNode(val index:Int,val name:String,val children:List<Int>,val meshIndex:Int?=null,val local:HTransform=HTransform())
class HGltfNodeGraph(val nodes:List<HGltfNode>){init{require(nodes.indices.all{nodes[it].index==it});require(nodes.all{n->n.children.all{it in nodes.indices}});require(nodes.all{n->n.children.none{it==n.index}});validateAcyclic()}
 private fun validateAcyclic(){val state=IntArray(nodes.size);fun visit(i:Int){require(state[i]!=1){"glTF node cycle"};if(state[i]==2)return;state[i]=1;nodes[i].children.forEach(::visit);state[i]=2};nodes.indices.forEach(::visit)}
 fun roots():List<HGltfNode>{val child=nodes.flatMap{it.children}.toSet();return nodes.filter{it.index !in child}}
 fun depthFirst():List<HGltfNode>{val out=mutableListOf<HGltfNode>();fun walk(i:Int){out+=nodes[i];nodes[i].children.forEach(::walk)};roots().forEach{walk(it.index)};return out}
}
