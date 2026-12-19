package com.hindengine.editor

object ScenePatch { fun apply(base:Map<String,String>,changes:List<SceneChange>):Map<String,String> { val out=base.toMutableMap();changes.forEach{c->if(c.after==null)out.remove(c.id) else out[c.id]=c.after};return out } }
