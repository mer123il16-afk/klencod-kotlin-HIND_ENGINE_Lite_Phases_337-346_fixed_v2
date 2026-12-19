package com.hindengine.editor

object HSkeletonTools {fun validate(s:HSkeleton):List<String>{val issues=mutableListOf<String>();s.bones.forEachIndexed{i,b->if(b.parent>=i)issues+="${b.name}: parent must precede child";if(b.parent < -1)issues+="${b.name}: invalid parent"};if(s.bones.map{it.name}.toSet().size!=s.bones.size)issues+="Duplicate bone names";return issues}
 fun children(s:HSkeleton,index:Int):List<Int>{require(index in s.bones.indices);return s.bones.indices.filter{s.bones[it].parent==index}}
 fun chainToRoot(s:HSkeleton,index:Int):List<Int>{require(index in s.bones.indices);val out=mutableListOf<Int>();var i=index;while(i>=0){out+=i;i=s.bones[i].parent};return out}
}
