package com.hindengine.editor

import org.json.JSONObject
import org.json.JSONArray
import java.io.File

data class SceneObject(val name: String, val x: Float, val y: Float, val z: Float, val sx: Float, val sy: Float, val sz: Float, val components: List<String>, val rx: Float = 0f, val ry: Float = 0f, val rz: Float = 0f, val colorHex: String = "#B8B8C2", val metallic: Float = 0f, val roughness: Float = 0.8f, val mass: Float = 1f, val gravity: Boolean = true, val lightIntensity: Float = 1f, val assetPath: String? = null)
data class SceneData(val name: String, val clear: FloatArray, val objects: List<SceneObject>, val warnings: List<String>)

object SceneLoader {
    fun load(file: File): SceneData {
        val root = JSONObject(file.readText())
        require(root.optString("scene_format") == "hind-scene-description") { "صيغة المشهد غير معروفة" }
        val scene = root.getJSONObject("scene")
        val env = scene.optJSONObject("environment") ?: JSONObject()
        val color = env.optJSONArray("clear_color")
        val clear = FloatArray(4) { i -> if (i == 3) 1f else (color?.optDouble(i, 0.12) ?: 0.12).toFloat().coerceIn(0f, 1f) }
        val arr = root.optJSONArray("objects")
        val objects = mutableListOf<SceneObject>()
        val warnings = mutableListOf<String>()
        if (arr != null) for (i in 0 until arr.length()) {
            val o = arr.optJSONObject(i) ?: continue
            val tr = o.optJSONObject("transform") ?: JSONObject()
            val p = tr.optJSONArray("position")
            val s = tr.optJSONArray("scale")
            val r = tr.optJSONArray("rotation")
            fun vec(a: org.json.JSONArray?, index: Int, fallback: Float) = (a?.optDouble(index, fallback.toDouble()) ?: fallback.toDouble()).toFloat().takeIf { it.isFinite() } ?: fallback
            val components = mutableListOf<String>()
            val cs = o.optJSONArray("components")
            if (cs != null) for (j in 0 until cs.length()) components += cs.optJSONObject(j)?.optString("type", "Unknown") ?: "Unknown"
            val material = o.optJSONObject("material") ?: JSONObject()
            objects += SceneObject(o.optString("name", "Object_$i"), vec(p,0,0f), vec(p,1,0f), vec(p,2,0f), vec(s,0,1f), vec(s,1,1f), vec(s,2,1f), components, vec(r,0,0f), vec(r,1,0f), vec(r,2,0f), material.optString("color", "#B8B8C2"), material.optDouble("metallic",0.0).toFloat().coerceIn(0f,1f), material.optDouble("roughness",0.8).toFloat().coerceIn(0.04f,1f), o.optDouble("mass",1.0).toFloat().coerceIn(0.01f,10000f), o.optBoolean("gravity",true), o.optDouble("light_intensity",1.0).toFloat().coerceIn(0f,2f), o.optString("asset_path", "").takeIf { it.isNotBlank() })
            if (components.any { it == "Script" || it.endsWith("Controller") || it == "Weapon" }) warnings += "${o.optString("name")}: السكربتات/المكونات الخاصة لم تُنفذ بعد"
        }
        return SceneData(scene.optString("name", file.nameWithoutExtension), clear, objects, warnings.distinct())
    }

    /** Synchronizes editable scene objects while preserving unknown fields on existing objects. */
    fun saveTransforms(file: File, scene: SceneData) {
        val root = JSONObject(file.readText())
        val oldObjects = root.optJSONArray("objects") ?: JSONArray()
        val byName = scene.objects.associateBy { it.name }
        val written = mutableSetOf<String>()
        val updatedObjects = JSONArray()
        for (i in 0 until oldObjects.length()) {
            val item = oldObjects.optJSONObject(i) ?: continue
            val name = item.optString("name")
            val obj = byName[name] ?: continue // deleted in editor
            val transform = item.optJSONObject("transform") ?: JSONObject().also { item.put("transform", it) }
            transform.put("position", JSONArray().put(obj.x.toDouble()).put(obj.y.toDouble()).put(obj.z.toDouble()))
            transform.put("rotation", JSONArray().put(obj.rx.toDouble()).put(obj.ry.toDouble()).put(obj.rz.toDouble()))
            transform.put("scale", JSONArray().put(obj.sx.toDouble()).put(obj.sy.toDouble()).put(obj.sz.toDouble()))
            val savedComponents = JSONArray()
            obj.components.forEach { savedComponents.put(JSONObject().put("type", it)) }
            item.put("components", savedComponents)
            item.put("material", JSONObject().put("color", obj.colorHex).put("metallic", obj.metallic.toDouble()).put("roughness", obj.roughness.toDouble()))
            item.put("mass", obj.mass.toDouble()).put("gravity", obj.gravity).put("light_intensity",obj.lightIntensity.toDouble())
            if (obj.assetPath.isNullOrBlank()) item.remove("asset_path") else item.put("asset_path", obj.assetPath)
            updatedObjects.put(item)
            written.add(name)
        }
        // New editor-created objects are serialized as native HIND scene objects.
        scene.objects.filter { it.name !in written }.forEach { obj ->
            val transform = JSONObject()
                .put("position", JSONArray().put(obj.x.toDouble()).put(obj.y.toDouble()).put(obj.z.toDouble()))
                .put("rotation", JSONArray().put(obj.rx.toDouble()).put(obj.ry.toDouble()).put(obj.rz.toDouble()))
                .put("scale", JSONArray().put(obj.sx.toDouble()).put(obj.sy.toDouble()).put(obj.sz.toDouble()))
            val components = JSONArray()
            obj.components.forEach { components.put(JSONObject().put("type", it)) }
            updatedObjects.put(JSONObject().put("name", obj.name).put("transform", transform).put("components", components).put("material", JSONObject().put("color",obj.colorHex).put("metallic",obj.metallic.toDouble()).put("roughness",obj.roughness.toDouble())).put("mass",obj.mass.toDouble()).put("gravity",obj.gravity).put("light_intensity",obj.lightIntensity.toDouble()).also { if (!obj.assetPath.isNullOrBlank()) it.put("asset_path", obj.assetPath) })
        }
        root.put("objects", updatedObjects)
        val temp = File(file.parentFile, file.name + ".tmp")
        temp.writeText(root.toString(2))
        if (!temp.renameTo(file)) { file.writeText(temp.readText()); temp.delete() }
    }

}
