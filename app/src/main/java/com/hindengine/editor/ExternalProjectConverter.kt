package com.hindengine.editor

import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/** Creates a safe HIND starter scene from recognized 3D assets while preserving the source project. */
object ExternalProjectConverter {
    data class Result(val sceneFile: File, val modelCount: Int, val unsupportedCount: Int, val notes: List<String>)

    fun createStarterProject(externalRoot: File, detectedEngine: String): Result {
        require(externalRoot.isDirectory) { "مجلد المشروع الخارجي غير موجود" }
        val allFiles = externalRoot.walkTopDown().filter { it.isFile && !it.name.startsWith("hind_") }.toList()
        val models = allFiles.filter { it.extension.lowercase() in setOf("glb", "gltf", "obj") }
        val unsupported = allFiles.count { it.extension.lowercase() in setOf("fbx", "blend", "unity", "tscn", "umap", "cs", "gd", "cpp", "h") }
        val hindRoot = File(externalRoot, "HIND_Converted_Project").apply { mkdirs() }
        val scenesDir = File(hindRoot, "scenes").apply { mkdirs() }
        val sceneObjects = JSONArray()
        val assetIndex = JSONArray()
        val notes = mutableListOf<String>()

        models.forEachIndexed { index, file ->
            val relative = file.relativeTo(externalRoot).path.replace('\\', '/')
            val objectName = file.nameWithoutExtension.ifBlank { "Imported_Model_$index" }
            val x = ((index % 5) - 2) * 2.5
            val z = (index / 5) * 2.5
            val components = JSONArray().put(JSONObject().put("type", "ExternalAssetReference").put("asset_path", "../$relative").put("format", file.extension.lowercase()))
            sceneObjects.put(JSONObject()
                .put("name", objectName)
                .put("transform", JSONObject()
                    .put("position", JSONArray().put(x).put(0.0).put(z))
                    .put("rotation", JSONArray().put(0).put(0).put(0))
                    .put("scale", JSONArray().put(1).put(1).put(1)))
                .put("components", components))
            assetIndex.put(JSONObject().put("source_path", "../$relative").put("format", file.extension.lowercase()).put("bytes", file.length()).put("status", "preserved_reference"))
        }

        if (models.isEmpty()) notes += "لم نعثر على GLB/GLTF/OBJ؛ تم إنشاء مشروع HIND فارغ كبداية."
        if (unsupported > 0) notes += "$unsupported ملفاً يحتاج محولاً متخصصاً ولم يتم تحويله تلقائياً."
        if (detectedEngine == "Unity" || detectedEngine == "Unreal Engine" || detectedEngine == "Godot") {
            notes += "تم الاحتفاظ بملفات المحرك الأصلي. لم يتم تحويل منطق اللعبة أو السكربتات أو الفيزياء أو الأنيميشن."
        }

        val scene = JSONObject()
            .put("scene_format", "hind-scene-description")
            .put("scene", JSONObject().put("name", "External Import Starter Scene").put("environment", JSONObject().put("clear_color", JSONArray().put(0.10).put(0.12).put(0.16).put(1.0))))
            .put("objects", sceneObjects)
        val sceneFile = File(scenesDir, "External_Import.hscene")
        sceneFile.writeText(scene.toString(2))

        val manifest = JSONObject()
            .put("format", "hind-project")
            .put("project_name", "Imported External Project")
            .put("project_version", 1)
            .put("source_engine", detectedEngine)
            .put("source_preserved", true)
            .put("starter_scene", "scenes/External_Import.hscene")
            .put("asset_references", assetIndex)
        File(hindRoot, "hind.json").writeText(manifest.toString(2))
        File(hindRoot, "conversion_report.json").writeText(JSONObject()
            .put("conversion", "starter_scene_only")
            .put("recognized_3d_assets", models.size)
            .put("unsupported_or_unconverted_files", unsupported)
            .put("notes", JSONArray(notes)).toString(2))

        notes += "العناصر المنشأة في المشهد هي مراجع للأصول وليست ضماناً لعرض كل صيغة هندسية بعد."
        return Result(sceneFile, models.size, unsupported, notes)
    }
}
