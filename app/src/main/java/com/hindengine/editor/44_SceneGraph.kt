package com.hindengine.editor

/** Hierarchical scene graph with cycle-safe parenting and stable IDs. */
data class HNode(val id:String, var name:String, var parentId:String?=null, val children:MutableList<String> = mutableListOf(), var enabled:Boolean=true)
class HSceneGraph {
    private val nodes=linkedMapOf<String,HNode>()
    fun add(node:HNode):Boolean { if(node.id.isBlank() || nodes.containsKey(node.id) || node.parentId?.let{!nodes.containsKey(it)}==true) return false; nodes[node.id]=node; node.parentId?.let{nodes[it]?.children?.add(node.id)}; return true }
    fun get(id:String)=nodes[id]
    fun all()=nodes.values.toList()
    fun roots()=nodes.values.filter{it.parentId==null}
    fun reparent(id:String,newParent:String?):Boolean { val n=nodes[id]?:return false; if(newParent==id || (newParent!=null && nodes[newParent]==null)) return false; var p=newParent; while(p!=null){if(p==id)return false;p=nodes[p]?.parentId}; n.parentId?.let{nodes[it]?.children?.remove(id)}; n.parentId=newParent; newParent?.let{nodes[it]?.children?.add(id)}; return true }
    fun remove(id:String,recursive:Boolean=true):Boolean { val n=nodes[id]?:return false; if(!recursive && n.children.isNotEmpty()) return false; n.children.toList().forEach{remove(it,true)}; n.parentId?.let{nodes[it]?.children?.remove(id)}; nodes.remove(id); return true }
}
