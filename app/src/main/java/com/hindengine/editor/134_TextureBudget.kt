package com.hindengine.editor

class TextureBudget(val maxBytes:Long) { private val entries=linkedMapOf<String,Long>(); init { require(maxBytes>0) }; val usedBytes get()=entries.values.sum(); fun put(id:String,bytes:Long):List<String> { require(id.isNotBlank()&&bytes>=0); entries.remove(id); val evicted=mutableListOf<String>(); while(entries.isNotEmpty()&&usedBytes+bytes>maxBytes) evicted.add(entries.keys.first().also { entries.remove(it) }); if(bytes<=maxBytes)entries[id]=bytes else evicted+=id; return evicted }; fun remove(id:String)=entries.remove(id)!=null }
