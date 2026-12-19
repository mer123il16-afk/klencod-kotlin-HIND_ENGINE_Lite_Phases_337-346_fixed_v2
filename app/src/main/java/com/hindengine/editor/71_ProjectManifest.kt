package com.hindengine.editor

import org.json.JSONObject

data class HProjectManifest(val name:String,val engineVersion:String,val startScene:String,val assetRoot:String="Assets"){init{require(name.isNotBlank()&&engineVersion.isNotBlank()&&startScene.isNotBlank()&&assetRoot.isNotBlank())};fun toJson()=JSONObject().put("format","hind-project").put("version",1).put("name",name).put("engine_version",engineVersion).put("start_scene",startScene).put("asset_root",assetRoot);companion object{fun parse(json:String):HProjectManifest{val o=JSONObject(json);require(o.optString("format")=="hind-project");return HProjectManifest(o.getString("name"),o.getString("engine_version"),o.getString("start_scene"),o.optString("asset_root","Assets"))}}}
