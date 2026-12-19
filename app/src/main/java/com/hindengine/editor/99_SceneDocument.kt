package com.hindengine.editor

import org.json.JSONArray
import org.json.JSONObject
/** Versioned, deterministic scene document codec. Unknown top-level fields are retained by callers. */
data class HSceneEntity(val id:String,val name:String,val transform:HTransform=HTransform(),val mesh:String?=null,val material:String?=null,val enabled:Boolean=true){init{require(id.isNotBlank()&&name.isNotBlank())}}
data class HSceneDocument(val name:String,val entities:List<HSceneEntity>,val version:Int=1){init{require(name.isNotBlank());require(version>0);require(entities.map{it.id}.toSet().size==entities.size)}
 fun toJson():String{val arr=JSONArray();entities.forEach{e->arr.put(JSONObject().put("id",e.id).put("name",e.name).put("enabled",e.enabled).put("mesh",e.mesh).put("material",e.material).put("position",vec(e.transform.position)).put("rotation",vec(e.transform.rotationDegrees)).put("scale",vec(e.transform.scale)))};return JSONObject().put("format","hind-scene").put("version",version).put("name",name).put("entities",arr).toString(2)}
 companion object{private fun vec(v:HVec3)=JSONArray().put(v.x.toDouble()).put(v.y.toDouble()).put(v.z.toDouble());fun parse(text:String):HSceneDocument{val r=JSONObject(text);require(r.optString("format")=="hind-scene");val a=r.getJSONArray("entities");fun v(o:JSONObject,k:String,d:HVec3):HVec3{val x=o.optJSONArray(k)?:return d;return HVec3(x.optDouble(0,d.x.toDouble()).toFloat(),x.optDouble(1,d.y.toDouble()).toFloat(),x.optDouble(2,d.z.toDouble()).toFloat())};val es=(0 until a.length()).map{i->val o=a.getJSONObject(i);HSceneEntity(o.getString("id"),o.getString("name"),HTransform(v(o,"position",HVec3(0f,0f,0f)),v(o,"rotation",HVec3(0f,0f,0f)),v(o,"scale",HVec3(1f,1f,1f))),o.optString("mesh").takeIf{it.isNotBlank()},o.optString("material").takeIf{it.isNotBlank()},o.optBoolean("enabled",true))};return HSceneDocument(r.optString("name","Scene"),es,r.optInt("version",1))}}
}
