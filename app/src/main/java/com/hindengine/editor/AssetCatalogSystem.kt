package com.hindengine.editor

import java.io.File
import java.security.MessageDigest
data class AssetRecord(val path:String,val extension:String,val bytes:Long,val sha256:String)
object AssetCatalogSystem {private val supported=setOf("glb","gltf","obj","png","jpg","jpeg","webp","wav","ogg","mp3","ttf","otf")
    fun scan(root:File,maxFiles:Int=10000):List<AssetRecord>{require(root.isDirectory);val out=mutableListOf<AssetRecord>();root.walkTopDown().filter{it.isFile}.take(maxFiles).forEach{f->val ext=f.extension.lowercase();if(ext in supported){val digest=MessageDigest.getInstance("SHA-256").digest(f.readBytes()).joinToString(""){"%02x".format(it)};out+=AssetRecord(f.relativeTo(root).invariantSeparatorsPath,ext,f.length(),digest)}};return out}
}
