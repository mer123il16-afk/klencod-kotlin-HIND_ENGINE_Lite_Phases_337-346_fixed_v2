package com.hindengine.editor

data class MipLevel(val width:Int,val height:Int,val level:Int) { init { require(width>0&&height>0&&level>=0) } }
object TextureMip { fun chain(width:Int,height:Int):List<MipLevel> { require(width>0&&height>0); val out=mutableListOf<MipLevel>(); var w=width;var h=height;var l=0; while(true){out+=MipLevel(w,h,l);if(w==1&&h==1)break;w=(w/2).coerceAtLeast(1);h=(h/2).coerceAtLeast(1);l++};return out } }
