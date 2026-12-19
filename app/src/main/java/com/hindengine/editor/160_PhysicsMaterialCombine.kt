package com.hindengine.editor

enum class CombineMode { AVERAGE,MIN,MAX,MULTIPLY }
object PhysicsMaterialCombine { fun combine(a:Float,b:Float,mode:CombineMode):Float { require(a.isFinite()&&b.isFinite()&&a>=0&&b>=0);return when(mode){CombineMode.AVERAGE->(a+b)/2f;CombineMode.MIN->minOf(a,b);CombineMode.MAX->maxOf(a,b);CombineMode.MULTIPLY->a*b} } }
