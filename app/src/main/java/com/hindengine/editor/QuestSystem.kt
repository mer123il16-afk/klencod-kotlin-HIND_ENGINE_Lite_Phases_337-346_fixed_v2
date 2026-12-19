package com.hindengine.editor

data class QuestObjective(val id:String,val required:Int=1,var progress:Int=0){val complete get()=progress>=required}
data class QuestDefinition(val id:String,val title:String,val objectives:List<QuestObjective>)
class QuestTracker {private val quests=linkedMapOf<String,QuestDefinition>()
    fun start(q:QuestDefinition){require(q.id.isNotBlank());quests[q.id]=q.copy(objectives=q.objectives.map{it.copy()})}
    fun advance(questId:String,objectiveId:String,amount:Int=1):Boolean {require(amount>=0);val q=quests[questId]?:return false;val o=q.objectives.firstOrNull{it.id==objectiveId}?:return false;o.progress=(o.progress+amount).coerceAtMost(o.required);return true}
    fun completed(questId:String)=quests[questId]?.objectives?.all{it.complete}==true
    fun active()=quests.values.toList()
}
