package com.hindengine.editor

object Projection { fun perspective(fovDegrees:Float,aspect:Float,near:Float,far:Float):FloatArray { require(fovDegrees in 1f..179f&&aspect>0&&near>0&&far>near); val f=1f/kotlin.math.tan(Math.toRadians((fovDegrees/2).toDouble())).toFloat(); return floatArrayOf(f/aspect,0f,0f,0f,0f,f,0f,0f,0f,0f,-(far+near)/(far-near),-1f,0f,0f,-2f*far*near/(far-near),0f) } }
