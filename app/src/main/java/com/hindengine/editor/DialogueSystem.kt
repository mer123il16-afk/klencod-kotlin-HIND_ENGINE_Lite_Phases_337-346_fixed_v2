package com.hindengine.editor

data class DialogueChoice(val text:String,val nextNode:String?)
data class DialogueNode(val id:String,val speaker:String,val text:String,val choices:List<DialogueChoice> = emptyList())
class DialogueGraph(nodes:List<DialogueNode>,startId:String){private val map=nodes.associateBy{it.id};var currentId:String?=startId;private set
    init {require(startId in map);require(nodes.map{it.id}.distinct().size==nodes.size);nodes.forEach{n->n.choices.forEach{c->require(c.nextNode==null||c.nextNode in map)}}}
    fun current()=currentId?.let{map[it]}
    fun choose(index:Int):DialogueNode? {val n=current()?:return null;val c=n.choices.getOrNull(index)?:return null;currentId=c.nextNode;return current()}
    fun end(){currentId=null}
}
