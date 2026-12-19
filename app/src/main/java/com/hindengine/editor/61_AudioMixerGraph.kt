package com.hindengine.editor

class HAudioMixer {private val gains=linkedMapOf<String,Float>();fun setBus(name:String,gain:Float){require(name.isNotBlank()&&gain in 0f..2f);gains[name]=gain};fun gain(name:String)=gains[name]?:1f;fun effectiveGain(bus:String,source:Float)= (gain(bus)*source.coerceIn(0f,2f)).coerceIn(0f,2f);fun buses()=gains.toMap()}
