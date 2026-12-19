package com.hindengine.editor

import kotlin.math.PI
data class CameraOrbit(var yaw:Float=0f,var pitch:Float=0.3f,var distance:Float=8f) { fun rotate(dx:Float,dy:Float){yaw=(yaw+dx)%(2f*PI.toFloat());pitch=(pitch+dy).coerceIn(-1.52f,1.52f)}; fun zoom(delta:Float,min:Float=1f,max:Float=100f){require(min>0&&max>=min);distance=(distance+delta).coerceIn(min,max)} }
