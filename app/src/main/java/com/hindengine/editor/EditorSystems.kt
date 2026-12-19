package com.hindengine.editor

/** Built-in component catalog. Metadata is intentionally explicit: unsupported runtime behavior is never implied. */
object ComponentRegistry {
    data class Definition(val id: String, val title: String, val description: String)
    val all = listOf(
        Definition("Transform", "Transform", "موقع ودوران وحجم العنصر"),
        Definition("MeshRenderer", "Mesh Renderer", "عرض مجسم العنصر"),
        Definition("MeshFilter", "Mesh Filter", "مرجع هندسة المجسم"),
        Definition("Camera", "Camera", "تعريف كاميرا للمشهد؛ التبديل runtime قيد التطوير"),
        Definition("DirectionalLight", "Directional Light", "مصدر ضوء اتجاهي؛ الإضاءة المتقدمة قيد التطوير"),
        Definition("BoxCollider", "Box Collider", "حدود تصادم صندوقية؛ محاكاة الفيزياء قيد التطوير"),
        Definition("RigidBody", "Rigid Body", "جسم فيزيائي؛ المحاكاة قيد التطوير"),
        Definition("AudioSource", "Audio Source", "مصدر صوت؛ التشغيل قيد التطوير"),
        Definition("Terrain", "Terrain", "تضاريس مولدة إجرائياً للمعاينة"),
        Definition("PlayerController", "Player Controller", "مكوّن تحكم؛ يحتاج سكربت runtime")
    )
    fun find(id: String) = all.firstOrNull { it.id == id }
}

class SceneHistory(private val limit: Int = 40) {
    private val undo = mutableListOf<SceneData>()
    private val redo = mutableListOf<SceneData>()
    fun push(scene: SceneData?) { if (scene == null) return; undo.add(scene); while (undo.size > limit) undo.removeAt(0); redo.clear() }
    fun undo(current: SceneData?): SceneData? { if (undo.isEmpty()) return null; if (current != null) redo.add(current); return undo.removeAt(undo.lastIndex) }
    fun redo(current: SceneData?): SceneData? { if (redo.isEmpty()) return null; if (current != null) undo.add(current); return redo.removeAt(redo.lastIndex) }
    fun clear() { undo.clear(); redo.clear() }
    fun canUndo() = undo.isNotEmpty()
    fun canRedo() = redo.isNotEmpty()
}

object SceneValidator {
    fun validate(scene: SceneData): List<String> {
        val issues = mutableListOf<String>()
        if (scene.objects.isEmpty()) issues += "المشهد لا يحتوي على عناصر."
        val duplicates = scene.objects.groupBy { it.name }.filterValues { it.size > 1 }.keys
        duplicates.forEach { issues += "اسم عنصر مكرر: $it" }
        scene.objects.forEach { o ->
            if (!listOf(o.x,o.y,o.z,o.rx,o.ry,o.rz,o.sx,o.sy,o.sz).all { it.isFinite() }) issues += "${o.name}: يوجد Transform غير صالح."
            if (o.sx <= 0f || o.sy <= 0f || o.sz <= 0f) issues += "${o.name}: الحجم يجب أن يكون أكبر من صفر."
            MaterialValidator.validate(o.colorHex,o.metallic,o.roughness)?.let { issues += "${o.name}: $it" }
            if (!o.mass.isFinite() || o.mass <= 0f) issues += "${o.name}: الكتلة يجب أن تكون أكبر من صفر."
            if (!o.lightIntensity.isFinite() || o.lightIntensity !in 0f..2f) issues += "${o.name}: شدة الإضاءة خارج النطاق."
            o.components.filter { ComponentRegistry.find(it) == null }.forEach { issues += "${o.name}: مكوّن غير معروف: $it" }
        }
        if (issues.isEmpty()) issues += "لم يتم العثور على أخطاء بنيوية أساسية. هذا الفحص لا يثبت أن اللعبة قابلة للتشغيل."
        return issues
    }
}

/** Small deterministic preview physics: gravity and ground-plane contact for RigidBody objects. */
class PhysicsPreview {
    private val verticalVelocity = mutableMapOf<String, Float>()
    fun reset() = verticalVelocity.clear()
    fun step(scene: SceneData, deltaSeconds: Float): SceneData {
        val dt = deltaSeconds.coerceIn(0f, 0.05f)
        val updated = scene.objects.map { obj ->
            if (!obj.components.contains("RigidBody") || !obj.gravity) return@map obj
            var velocity = (verticalVelocity[obj.name] ?: 0f) - 9.81f * dt
            var y = obj.y + velocity * dt
            val floor = 0.5f * obj.sy.coerceAtLeast(0.05f) - 1.1f
            if (y < floor) { y = floor; velocity = 0f }
            verticalVelocity[obj.name] = velocity
            obj.copy(y = y)
        }
        return scene.copy(objects = updated)
    }
}

object MaterialValidator {
    fun validate(color: String, metallic: Float, roughness: Float): String? {
        if (!color.matches(Regex("#[0-9A-Fa-f]{6}"))) return "اللون يجب أن يكون بصيغة #RRGGBB"
        if (!metallic.isFinite() || metallic !in 0f..1f) return "Metallic يجب أن يكون بين 0 و1"
        if (!roughness.isFinite() || roughness !in 0.04f..1f) return "Roughness يجب أن يكون بين 0.04 و1"
        return null
    }
}
