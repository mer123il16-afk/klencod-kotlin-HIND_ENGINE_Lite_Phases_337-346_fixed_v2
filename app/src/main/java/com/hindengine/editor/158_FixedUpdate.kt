package com.hindengine.editor

data class FixedUpdateResult(val steps:Int,val accumulator:Double,val droppedSeconds:Double)
class FixedUpdate(private val stepSeconds:Double=1.0/60.0,private val maxSteps:Int=5) { init { require(stepSeconds>0&&maxSteps>0) }; private var acc=0.0; fun advance(delta:Double):FixedUpdateResult { require(delta.isFinite()&&delta>=0); acc+=delta.coerceAtMost(1.0);val available=(acc/stepSeconds).toInt();val steps=available.coerceAtMost(maxSteps);acc-=steps*stepSeconds;var dropped=0.0;if(available>maxSteps){val keep=acc%stepSeconds;dropped=acc-keep;acc=keep};return FixedUpdateResult(steps,acc,dropped) }; fun reset(){acc=0.0} }
