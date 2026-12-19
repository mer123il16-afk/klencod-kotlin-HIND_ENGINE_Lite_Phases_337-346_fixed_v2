package com.hindengine.editor

data class HTextureInfo(val path:String,val width:Int,val height:Int,val channels:Int,val srgb:Boolean=true){ init { require(path.isNotBlank()); require(width>0&&height>0&&channels in 1..4) }; val estimatedRgbaBytes:Long get()=width.toLong()*height*4L }
object HTextureBudget { fun estimateMipChainBytes(w:Int,h:Int,bytesPerPixel:Int=4):Long { require(w>0&&h>0&&bytesPerPixel>0); var x=w;var y=h;var total=0L; while(true){total+=x.toLong()*y*bytesPerPixel;if(x==1&&y==1)break;x=(x/2).coerceAtLeast(1);y=(y/2).coerceAtLeast(1)};return total } }
