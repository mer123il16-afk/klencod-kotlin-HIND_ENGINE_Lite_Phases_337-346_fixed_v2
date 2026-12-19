package com.hindengine.editor

class HObjectPool<T>(private val factory:()->T,private val reset:(T)->Unit={},private val maxSize:Int=128){init{require(maxSize>0)};private val free=mutableListOf<T>();fun obtain():T=if(free.isEmpty())factory() else free.removeAt(free.lastIndex);fun release(item:T){if(free.size<maxSize){reset(item);free.add(item)}};fun available()=free.size;fun clear(){free.clear()}}
