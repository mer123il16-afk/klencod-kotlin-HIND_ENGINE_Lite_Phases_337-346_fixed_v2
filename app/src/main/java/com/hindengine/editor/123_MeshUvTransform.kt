package com.hindengine.editor

data class UvTransform(val offsetU: Float=0f,val offsetV: Float=0f,val scaleU: Float=1f,val scaleV: Float=1f,val rotationRadians: Float=0f) {
    fun apply(u: Float,v: Float): Pair<Float,Float> { val x=u*scaleU; val y=v*scaleV; val c=kotlin.math.cos(rotationRadians); val s=kotlin.math.sin(rotationRadians); return (x*c-y*s+offsetU) to (x*s+y*c+offsetV) }
}
