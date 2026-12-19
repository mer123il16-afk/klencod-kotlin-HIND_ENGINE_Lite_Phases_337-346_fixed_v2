package com.hindengine.editor

data class SceneObjectSnapshot(
    val name: String,
    val position: List<Float>,
    val rotation: List<Float>,
    val scale: List<Float>,
    val components: List<String>,
    val roughness: Float = 0.8f,
    val metallic: Float = 0f
)

data class SceneAuditIssue(val severity: Severity, val objectName: String?, val message: String)
enum class Severity { INFO, WARNING, ERROR }

object SceneIntegrityAudit {
    private val knownComponents = setOf(
        "Transform", "MeshRenderer", "Camera", "DirectionalLight", "PointLight", "SpotLight",
        "BoxCollider", "SphereCollider", "RigidBody", "AudioSource", "PlayerController", "Terrain",
        "Animator", "Script", "Weapon", "CharacterController"
    )

    fun inspect(objects: List<SceneObjectSnapshot>): List<SceneAuditIssue> {
        val issues = mutableListOf<SceneAuditIssue>()
        if (objects.isEmpty()) issues += SceneAuditIssue(Severity.WARNING, null, "المشهد لا يحتوي عناصر")
        objects.groupBy { it.name }.filterValues { it.size > 1 }.keys.forEach {
            issues += SceneAuditIssue(Severity.ERROR, it, "اسم العنصر مكرر")
        }
        objects.forEach { obj ->
            if (obj.name.isBlank()) issues += SceneAuditIssue(Severity.ERROR, null, "يوجد عنصر بلا اسم")
            val vectors = listOf("Position" to obj.position, "Rotation" to obj.rotation, "Scale" to obj.scale)
            vectors.forEach { (label, values) ->
                if (values.size != 3 || values.any { !it.isFinite() }) {
                    issues += SceneAuditIssue(Severity.ERROR, obj.name, "$label يجب أن يحتوي ثلاث قيم رقمية منتهية")
                }
            }
            if (obj.scale.size == 3 && obj.scale.any { it == 0f }) issues += SceneAuditIssue(Severity.WARNING, obj.name, "مقياس العنصر يحتوي صفراً وقد يجعله غير مرئي")
            if (!obj.roughness.isFinite() || obj.roughness !in 0.04f..1f) issues += SceneAuditIssue(Severity.WARNING, obj.name, "قيمة Roughness خارج المجال المدعوم")
            if (!obj.metallic.isFinite() || obj.metallic !in 0f..1f) issues += SceneAuditIssue(Severity.WARNING, obj.name, "قيمة Metallic خارج المجال المدعوم")
            (obj.components - knownComponents).forEach { component ->
                issues += SceneAuditIssue(Severity.WARNING, obj.name, "مكوّن غير معروف للمراجع الحالي: $component")
            }
        }
        return issues
    }
}
