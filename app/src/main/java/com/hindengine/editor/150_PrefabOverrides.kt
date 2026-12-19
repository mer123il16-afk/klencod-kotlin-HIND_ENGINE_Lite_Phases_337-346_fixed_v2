package com.hindengine.editor

data class PrefabOverride(val path:String,val value:String) { init { require(path.isNotBlank()) } }
object PrefabOverrides { fun merge(defaults:Map<String,String>,overrides:List<PrefabOverride>)=defaults.toMutableMap().apply{overrides.forEach{put(it.path,it.value)}} }
