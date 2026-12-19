package com.hindengine.editor

import java.io.File
object HImportSecurity {fun safeDestination(root:File,relative:String):File{require(relative.isNotBlank());val base=root.canonicalFile;val target=File(base,relative).canonicalFile;require(target.path.startsWith(base.path+File.separator)||target==base){"مسار غير مسموح"};return target};fun isAllowedAsset(fileName:String):Boolean{val ext=fileName.substringAfterLast('.',"").lowercase();return ext in setOf("glb","gltf","obj","mtl","png","jpg","jpeg","webp","wav","ogg","mp3","ttf","otf","hscene","hanim","json")}}
