package com.hindengine.editor

import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/** Keyframe animation data. Linear interpolation is deliberately explicit; no skeletal skinning yet. */
data class TransformKey(val time: Float, val x: Float, val y: Float, val z: Float, val rx: Float = 0f, val ry: Float = 0f, val rz: Float = 0f)
data class AnimationClip(val name: String, val target: String, val duration: Float, val keys: List<TransformKey>, val loop: Boolean = false)
object AnimationSystem {
    fun validate(clip: AnimationClip): String? {
        if (clip.name.isBlank() || clip.target.isBlank()) return "اسم الحركة والعنصر مطلوبان"
        if (!clip.duration.isFinite() || clip.duration <= 0f || clip.duration > 600f) return "مدة الحركة يجب أن تكون بين 0 و600 ثانية"
        if (clip.keys.size < 2) return "الحركة تحتاج مفتاحين على الأقل"
        if (clip.keys.any { !it.time.isFinite() || it.time < 0f || it.time > clip.duration || !listOf(it.x,it.y,it.z,it.rx,it.ry,it.rz).all(Float::isFinite) }) return "توجد قيمة Keyframe غير صالحة"
        if (clip.keys.zipWithNext().any { it.first.time >= it.second.time }) return "أوقات المفاتيح يجب أن تكون متزايدة"
        return null
    }
    fun evaluate(clip: AnimationClip, seconds: Float): TransformKey {
        val t = if (clip.loop) ((seconds % clip.duration) + clip.duration) % clip.duration else seconds.coerceIn(0f, clip.duration)
        val a = clip.keys.lastOrNull { it.time <= t } ?: clip.keys.first()
        val b = clip.keys.firstOrNull { it.time >= t } ?: clip.keys.last()
        if (a === b || b.time <= a.time) return a
        val f = ((t-a.time)/(b.time-a.time)).coerceIn(0f,1f)
        fun mix(x:Float,y:Float)=x+(y-x)*f
        return TransformKey(t,mix(a.x,b.x),mix(a.y,b.y),mix(a.z,b.z),mix(a.rx,b.rx),mix(a.ry,b.ry),mix(a.rz,b.rz))
    }
    fun save(file: File, clip: AnimationClip) {
        require(validate(clip) == null) { validate(clip) ?: "Invalid clip" }
        val keys=JSONArray(); clip.keys.forEach { keys.put(JSONObject().put("time",it.time).put("position",JSONArray().put(it.x).put(it.y).put(it.z)).put("rotation",JSONArray().put(it.rx).put(it.ry).put(it.rz))) }
        file.parentFile?.mkdirs(); file.writeText(JSONObject().put("format","hind-animation-v1").put("name",clip.name).put("target",clip.target).put("duration",clip.duration).put("loop",clip.loop).put("keys",keys).toString(2))
    }
}
