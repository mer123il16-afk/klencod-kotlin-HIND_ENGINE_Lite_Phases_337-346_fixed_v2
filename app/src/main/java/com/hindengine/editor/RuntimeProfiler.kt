package com.hindengine.editor

/** Lightweight rolling profiler. Call begin/end around named engine sections. */
class RuntimeProfiler(private val window:Int=120){private data class Sample(var start:Long=0L,val values:MutableList<Double> = mutableListOf());private val samples=linkedMapOf<String,Sample>()
    fun begin(name:String){require(name.isNotBlank());samples.getOrPut(name){Sample()}.start=System.nanoTime()}
    fun end(name:String):Double {val s=samples[name]?:return 0.0;if(s.start==0L)return 0.0;val ms=(System.nanoTime()-s.start)/1_000_000.0;s.start=0L;s.values+=ms;if(s.values.size>window)s.values.removeAt(0);return ms}
    fun report():Map<String,Map<String,Double>> = samples.mapValues{(_,s)->val v=s.values;if(v.isEmpty()) emptyMap() else mapOf("avgMs" to v.average(),"maxMs" to (v.maxOrNull()?:0.0),"lastMs" to v.last())}
    fun clear(){samples.clear()}
}
