package com.hindengine.editor

import java.io.File

fun main() {
    check(SceneAssetReference.normalize("Assets/Models/soldier.glb") == "Assets/Models/soldier.glb")
    check(SceneAssetReference.normalize("Assets\\Models\\tank.glb") == "Assets/Models/tank.glb")
    val rejected = listOf("../outside.glb", "Assets/../../outside.glb", "/sdcard/model.glb", "C:/model.glb", "Assets//model.glb", "Assets/./model.glb")
    rejected.forEach { path ->
        check(runCatching { SceneAssetReference.normalize(path) }.isFailure) { "Expected unsafe path to be rejected: $path" }
    }
    val root = createTempDir(prefix = "hind-project-")
    try {
        val asset = File(root, "Assets/Models/test.glb")
        check(asset.parentFile!!.mkdirs())
        asset.writeBytes(byteArrayOf(1, 2, 3))
        check(SceneAssetReference.resolve(root, "Assets/Models/test.glb").isFile)
        check(runCatching { SceneAssetReference.resolve(root, "../escape") }.isFailure)
    } finally { root.deleteRecursively() }
    println("SceneAssetReference: 10 assertions passed")
}
