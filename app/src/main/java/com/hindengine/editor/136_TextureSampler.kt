package com.hindengine.editor

enum class TextureWrap { REPEAT, CLAMP, MIRROR }
enum class TextureFilter { NEAREST, LINEAR, TRILINEAR }
data class TextureSampler(val wrapU:TextureWrap=TextureWrap.REPEAT,val wrapV:TextureWrap=TextureWrap.REPEAT,val min:TextureFilter=TextureFilter.LINEAR,val mag:TextureFilter=TextureFilter.LINEAR) { init { require(mag!=TextureFilter.TRILINEAR) } }
