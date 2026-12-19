package com.hindengine.editor

enum class TextDirection { LTR, RTL }
class LocalizationSystem(private val tables:Map<String,Map<String,String>>,initialLocale:String="ar") {var locale:String=initialLocale;private set
    fun setLocale(code:String):Boolean {if(code !in tables)return false;locale=code;return true}
    fun text(key:String,vararg args:Any):String {val raw=tables[locale]?.get(key)?:tables["en"]?.get(key)?:key;return try{raw.format(*args)}catch(_:Exception){raw}}
    fun direction()=if(locale.startsWith("ar")||locale.startsWith("fa")||locale.startsWith("he"))TextDirection.RTL else TextDirection.LTR
}
