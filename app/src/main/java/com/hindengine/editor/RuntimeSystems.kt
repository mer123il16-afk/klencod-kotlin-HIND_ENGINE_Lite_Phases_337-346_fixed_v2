package com.hindengine.editor

import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

/** Input-driven third-person character motor. Units are meters; call step with a clamped frame delta. */
data class CharacterInput(val forward: Float = 0f, val strafe: Float = 0f, val jumpPressed: Boolean = false)
data class CharacterState(
    val x: Float = 0f, val y: Float = 0f, val z: Float = 0f,
    val velocityY: Float = 0f, val yawDegrees: Float = 0f, val grounded: Boolean = true
)
class CharacterMotor(
    var walkSpeed: Float = 4.5f,
    var sprintMultiplier: Float = 1.65f,
    var jumpSpeed: Float = 5.2f,
    var gravity: Float = 18f
) {
    fun step(state: CharacterState, input: CharacterInput, deltaSeconds: Float, cameraYawDegrees: Float, sprint: Boolean = false): CharacterState {
        val dt = deltaSeconds.coerceIn(0f, 0.05f)
        val f = input.forward.coerceIn(-1f, 1f)
        val s = input.strafe.coerceIn(-1f, 1f)
        val len = sqrt(f*f + s*s).coerceAtLeast(1f)
        val localF = f / len; val localS = s / len
        val yaw = Math.toRadians(cameraYawDegrees.toDouble())
        val dx = (sin(yaw) * localF + cos(yaw) * localS).toFloat()
        val dz = (-cos(yaw) * localF + sin(yaw) * localS).toFloat()
        val speed = walkSpeed.coerceAtLeast(0f) * if (sprint) sprintMultiplier.coerceAtLeast(1f) else 1f
        var vy = state.velocityY
        var grounded = state.grounded
        if (input.jumpPressed && grounded) { vy = jumpSpeed.coerceAtLeast(0f); grounded = false }
        vy -= gravity.coerceAtLeast(0f) * dt
        var y = state.y + vy * dt
        if (y <= 0f) { y = 0f; vy = 0f; grounded = true }
        val moving = kotlin.math.abs(f) + kotlin.math.abs(s) > 0.001f
        val facing = if (moving) Math.toDegrees(kotlin.math.atan2(dx.toDouble(), -dz.toDouble())).toFloat() else state.yawDegrees
        return CharacterState(state.x + dx*speed*dt, y, state.z + dz*speed*dt, vy, facing, grounded)
    }
}

enum class CameraMode { FIRST_PERSON, THIRD_PERSON }
data class CameraPose(val x: Float, val y: Float, val z: Float, val targetX: Float, val targetY: Float, val targetZ: Float)
class FollowCamera(var mode: CameraMode = CameraMode.THIRD_PERSON, var distance: Float = 4f, var height: Float = 1.6f) {
    fun pose(player: CharacterState): CameraPose {
        val yaw = Math.toRadians(player.yawDegrees.toDouble())
        val d = if (mode == CameraMode.FIRST_PERSON) 0.08f else distance.coerceIn(1f, 15f)
        val h = if (mode == CameraMode.FIRST_PERSON) 1.55f else height.coerceIn(0.5f, 6f)
        val cx = player.x - sin(yaw).toFloat()*d
        val cz = player.z + cos(yaw).toFloat()*d
        return CameraPose(cx, player.y+h, cz, player.x, player.y+h*0.85f, player.z)
    }
}

data class Aabb(val minX: Float, val minY: Float, val minZ: Float, val maxX: Float, val maxY: Float, val maxZ: Float) {
    fun intersects(other: Aabb): Boolean = minX <= other.maxX && maxX >= other.minX && minY <= other.maxY && maxY >= other.minY && minZ <= other.maxZ && maxZ >= other.minZ
    companion object {
        fun fromObject(o: SceneObject): Aabb {
            val hx = o.sx.coerceAtLeast(0.001f)*0.5f; val hy=o.sy.coerceAtLeast(0.001f)*0.5f; val hz=o.sz.coerceAtLeast(0.001f)*0.5f
            return Aabb(o.x-hx,o.y-hy,o.z-hz,o.x+hx,o.y+hy,o.z+hz)
        }
    }
}
data class CollisionPair(val first: String, val second: String)
class CollisionWorld {
    /** Broad-phase all-pairs AABB test. Suitable for small editor previews, not large production worlds. */
    fun detect(objects: List<SceneObject>): List<CollisionPair> {
        val colliders = objects.filter { "BoxCollider" in it.components || "RigidBody" in it.components }
        val hits = mutableListOf<CollisionPair>()
        for (i in colliders.indices) for (j in i+1 until colliders.size) {
            val a=colliders[i]; val b=colliders[j]
            if (Aabb.fromObject(a).intersects(Aabb.fromObject(b))) hits += CollisionPair(a.name,b.name)
        }
        return hits
    }
}

/** Local slot save/load. Writes atomically and validates the format before replacing a slot. */
object RuntimeSaveStore {
    private const val FORMAT = "hind-runtime-save"
    fun save(slot: File, scene: SceneData, player: CharacterState, levelId: String = scene.name) {
        val objects=JSONArray()
        scene.objects.forEach { o ->
            objects.put(JSONObject().put("name",o.name).put("position",JSONArray().put(o.x).put(o.y).put(o.z))
                .put("rotation",JSONArray().put(o.rx).put(o.ry).put(o.rz)).put("scale",JSONArray().put(o.sx).put(o.sy).put(o.sz))
                .put("components",JSONArray(o.components)).put("color",o.colorHex).put("metallic",o.metallic).put("roughness",o.roughness)
                .put("mass",o.mass).put("gravity",o.gravity).put("lightIntensity",o.lightIntensity))
        }
        val p=JSONObject().put("x",player.x).put("y",player.y).put("z",player.z).put("velocityY",player.velocityY).put("yaw",player.yawDegrees).put("grounded",player.grounded)
        val root=JSONObject().put("format",FORMAT).put("version",1).put("level",levelId).put("savedAt",System.currentTimeMillis()).put("player",p).put("objects",objects)
        slot.parentFile?.mkdirs()
        val tmp=File(slot.parentFile,slot.name+".tmp"); tmp.writeText(root.toString(2))
        if (!tmp.renameTo(slot)) { slot.writeText(tmp.readText()); tmp.delete() }
    }
    data class Loaded(val levelId: String, val player: CharacterState, val objects: List<SceneObject>, val savedAt: Long)
    fun load(slot: File): Loaded {
        require(slot.isFile) { "ملف الحفظ غير موجود" }
        val root=JSONObject(slot.readText())
        require(root.optString("format")==FORMAT && root.optInt("version")==1) { "صيغة ملف الحفظ غير مدعومة" }
        val p=root.getJSONObject("player")
        val player=CharacterState(p.optDouble("x",0.0).toFloat(),p.optDouble("y",0.0).toFloat(),p.optDouble("z",0.0).toFloat(),p.optDouble("velocityY",0.0).toFloat(),p.optDouble("yaw",0.0).toFloat(),p.optBoolean("grounded",true))
        val arr=root.optJSONArray("objects") ?: JSONArray(); val objects=mutableListOf<SceneObject>()
        fun v(a:JSONArray?,i:Int,d:Float)=a?.optDouble(i,d.toDouble())?.toFloat() ?: d
        for(i in 0 until arr.length()) {
            val o=arr.getJSONObject(i); val pos=o.optJSONArray("position"); val rot=o.optJSONArray("rotation"); val scale=o.optJSONArray("scale")
            val comps=o.optJSONArray("components") ?: JSONArray(); val types=(0 until comps.length()).map { comps.optString(it) }
            objects += SceneObject(o.optString("name","Object_$i"),v(pos,0,0f),v(pos,1,0f),v(pos,2,0f),v(scale,0,1f),v(scale,1,1f),v(scale,2,1f),types,v(rot,0,0f),v(rot,1,0f),v(rot,2,0f),o.optString("color","#B8B8C2"),o.optDouble("metallic",0.0).toFloat(),o.optDouble("roughness",0.8).toFloat(),o.optDouble("mass",1.0).toFloat(),o.optBoolean("gravity",true),o.optDouble("lightIntensity",1.0).toFloat())
        }
        return Loaded(root.optString("level","Untitled"),player,objects,root.optLong("savedAt",0L))
    }
}
