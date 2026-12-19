package com.hindengine.editor

data class TextureDescriptor(val width:Int,val height:Int,val channels:Int,val format:String) { init { require(width>0&&height>0&&channels in 1..4&&format in setOf("R8","RG8","RGB8","RGBA8")) }; val estimatedBytes get()=width.toLong()*height*channels }
