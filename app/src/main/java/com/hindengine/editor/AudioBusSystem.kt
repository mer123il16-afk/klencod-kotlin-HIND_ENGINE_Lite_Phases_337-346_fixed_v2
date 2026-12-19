package com.hindengine.editor

data class AudioBus(val name:String,var volume:Float=1f,var muted:Boolean=false)
class AudioMixerSystem {private val buses=linkedMapOf<String,AudioBus>("Master" to AudioBus("Master"),"Music" to AudioBus("Music"),"SFX" to AudioBus("SFX"),"Voice" to AudioBus("Voice"))
    fun create(name:String):AudioBus {require(name.isNotBlank());return buses.getOrPut(name){AudioBus(name)}}
    fun setVolume(name:String,value:Float){create(name).volume=value.coerceIn(0f,1f)}
    fun mute(name:String,value:Boolean){create(name).muted=value}
    fun effectiveVolume(name:String):Float {val b=buses[name]?:return 0f;val master=buses.getValue("Master");return if(b.muted||master.muted)0f else b.volume*master.volume}
    fun snapshot()=buses.values.map{it.copy()}
}
