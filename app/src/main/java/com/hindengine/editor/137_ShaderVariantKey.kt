package com.hindengine.editor

data class ShaderVariantKey(val lighting:Boolean,val textured:Boolean,val skinned:Boolean,val shadows:Boolean,val fog:Boolean) { fun stableKey()=listOf(lighting,textured,skinned,shadows,fog).joinToString(""){if(it)"1" else "0"} }
