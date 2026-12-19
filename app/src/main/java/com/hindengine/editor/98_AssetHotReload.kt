package com.hindengine.editor

/** Tracks file fingerprints; the host is responsible for reloading decoded GPU/audio resources. */
class HAssetHotReload {private val fingerprints=mutableMapOf<String,String>();fun scan(current:Map<String,String>):List<String>{val changed=current.filter{(k,v)->fingerprints[k]!=v}.keys.toList();fingerprints.clear();fingerprints.putAll(current);return changed};fun forget(id:String){fingerprints.remove(id)};fun snapshot()=fingerprints.toMap()}
