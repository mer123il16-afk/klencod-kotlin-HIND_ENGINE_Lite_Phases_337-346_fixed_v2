package com.hindengine.editor

data class HTexturePixels(val width:Int,val height:Int,val rgba:ByteArray,val srgb:Boolean=true){init{require(width>0&&height>0);require(width.toLong()*height*4==rgba.size.toLong())}
 fun sampleNearest(u:Float,v:Float):Int {val x=(u.coerceIn(0f,0.999999f)*width).toInt();val y=((1f-v.coerceIn(0f,0.999999f))*height).toInt().coerceIn(0,height-1);val i=(y*width+x)*4;return ((rgba[i].toInt() and 255) shl 24) or ((rgba[i+1].toInt() and 255) shl 16) or ((rgba[i+2].toInt() and 255) shl 8) or (rgba[i+3].toInt() and 255)}
 val byteSize get()=rgba.size.toLong()
}
