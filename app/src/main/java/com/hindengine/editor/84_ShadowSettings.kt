package com.hindengine.editor

data class HShadowSettings(val enabled:Boolean=true,val mapSize:Int=1024,val bias:Float=0.001f,val normalBias:Float=0.02f,val cascades:Int=1,val distance:Float=80f){init{require(mapSize in setOf(256,512,1024,2048,4096));require(bias>=0&&normalBias>=0);require(cascades in 1..4);require(distance>0)}
 fun estimatedBytes():Long=if(enabled)mapSize.toLong()*mapSize*4*cascades else 0L
}
