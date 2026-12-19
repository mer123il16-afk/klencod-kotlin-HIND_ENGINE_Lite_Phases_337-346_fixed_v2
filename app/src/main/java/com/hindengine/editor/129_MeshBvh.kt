package com.hindengine.editor

data class BvhNode(val bounds: SphereBounds,val left: Int=-1,val right: Int=-1,val first: Int=0,val count: Int=0) { init { require(left>=-1&&right>=-1&&first>=0&&count>=0) }; val leaf get()=left<0&&right<0 }
object BvhValidation { fun validate(nodes:List<BvhNode>):Boolean { if(nodes.isEmpty())return true; return nodes.indices.all{i->val n=nodes[i]; (n.leaf || (n.left in nodes.indices && n.right in nodes.indices && n.left!=i && n.right!=i)) } } }
