package com.hindengine.editor

import org.json.JSONArray
import org.json.JSONObject
import java.io.File

data class UiElement(val id:String, val type:String, val text:String, val x:Float, val y:Float, val width:Float, val height:Float, val color:String="#FFFFFFFF")
object UiCanvasSystem {
    val types=listOf("Panel","Text","Button","Image","ProgressBar","VirtualJoystick")
    fun validate(e:UiElement):String? {
        if(e.id.isBlank() || e.id.length>64) return "معرّف العنصر غير صالح"
        if(e.type !in types) return "نوع واجهة غير مدعوم"
        if(!listOf(e.x,e.y,e.width,e.height).all(Float::isFinite) || e.width<=0 || e.height<=0) return "أبعاد الواجهة غير صالحة"
        if(!e.color.matches(Regex("#[0-9A-Fa-f]{8}"))) return "اللون يجب أن يكون #AARRGGBB"
        return null
    }
    fun save(file:File, elements:List<UiElement>) {
        elements.forEach { require(validate(it)==null) { validate(it) ?: "Invalid UI element" } }
        require(elements.map{it.id}.distinct().size==elements.size) { "معرّفات عناصر الواجهة مكررة" }
        val arr=JSONArray(); elements.forEach { arr.put(JSONObject().put("id",it.id).put("type",it.type).put("text",it.text).put("x",it.x).put("y",it.y).put("width",it.width).put("height",it.height).put("color",it.color)) }
        file.parentFile?.mkdirs(); file.writeText(JSONObject().put("format","hind-ui-v1").put("canvas",JSONObject().put("width",1920).put("height",1080)).put("elements",arr).toString(2))
    }
}
