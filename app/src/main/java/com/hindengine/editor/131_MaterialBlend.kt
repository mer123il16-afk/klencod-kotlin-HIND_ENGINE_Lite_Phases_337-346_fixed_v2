package com.hindengine.editor

enum class BlendMode { OPAQUE, MASK, ALPHA, ADDITIVE }
object MaterialBlend { fun isTransparent(mode:BlendMode)=mode==BlendMode.ALPHA||mode==BlendMode.ADDITIVE; fun sortBucket(mode:BlendMode)=if(isTransparent(mode)) 1 else 0 }
