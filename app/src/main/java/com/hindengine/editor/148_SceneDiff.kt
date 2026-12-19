package com.hindengine.editor

data class SceneChange(val id:String,val before:String?,val after:String?)
object SceneDiff {
    fun compare(before:Map<String,String>, after:Map<String,String>): List<SceneChange> {
        return (before.keys + after.keys).toSortedSet().mapNotNull { id ->
            val a=before[id]; val b=after[id]
            if(a==b) null else SceneChange(id,a,b)
        }
    }
}
