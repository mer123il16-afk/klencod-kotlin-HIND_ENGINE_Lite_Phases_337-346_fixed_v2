package com.hindengine.editor

import kotlin.math.*
data class HEnvironment(val ambientColor:HVec3=HVec3(.2f,.2f,.2f),val ambientIntensity:Float=.3f,val exposure:Float=1f,val fogColor:HVec3=HVec3(.5f,.5f,.5f),val fogDensity:Float=0f){init{require(ambientIntensity>=0&&exposure>0&&fogDensity>=0)}
 fun fogFactor(distance:Float):Float=(1f-exp(-fogDensity*max(0f,distance))).coerceIn(0f,1f)
 fun applyExposure(color:HVec3)=color*(exposure)
}
