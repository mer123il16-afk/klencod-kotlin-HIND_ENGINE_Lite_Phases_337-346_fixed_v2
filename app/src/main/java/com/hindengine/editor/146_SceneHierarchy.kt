package com.hindengine.editor

data class HierarchyNode(val id:String,val parentId:String?=null,val name:String) { init { require(id.isNotBlank()&&name.isNotBlank()&&parentId!=id) } }
object SceneHierarchy { fun validate(nodes:List<HierarchyNode>):List<String> { val errors=mutableListOf<String>(); val ids=nodes.map{it.id}.toSet(); if(ids.size!=nodes.size)errors+="duplicate ids"; nodes.forEach{if(it.parentId!=null&&it.parentId !in ids)errors+="missing parent:${it.id}"}; val map=nodes.associateBy{it.id}; nodes.forEach{n->var p=n.parentId;val seen=mutableSetOf(n.id);while(p!=null){if(!seen.add(p)){errors+="cycle:${n.id}";break};p=map[p]?.parentId}};return errors.distinct() } }
