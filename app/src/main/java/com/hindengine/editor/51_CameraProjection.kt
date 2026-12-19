package com.hindengine.editor

import kotlin.math.*
data class HCameraProjection(val fovDegrees:Float=60f,val aspect:Float=1.6f,val near:Float=0.1f,val far:Float=1000f){ init { require(fovDegrees in 1f..179f);require(aspect>0f);require(near>0f&&far>near) }; fun projectDirection(v:HVec3):Pair<Float,Float>? { if(v.z>=-near)return null; val f=1f/tan(Math.toRadians((fovDegrees/2).toDouble())).toFloat(); return (v.x*f/(aspect*-v.z)) to (v.y*f/(-v.z)) } }
