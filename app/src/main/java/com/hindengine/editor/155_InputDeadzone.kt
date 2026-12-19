package com.hindengine.editor

object InputDeadzone { fun apply(value:Float,deadzone:Float):Float { require(value.isFinite()&&deadzone in 0f..0.99f); val v=value.coerceIn(-1f,1f); if(kotlin.math.abs(v)<=deadzone)return 0f; return (kotlin.math.sign(v)*(kotlin.math.abs(v)-deadzone)/(1f-deadzone)).coerceIn(-1f,1f) } }
