package com.hindengine.editor

data class ScriptManifest(val id:String,val entryPoint:String,val apiVersion:Int,val capabilities:Set<String>) { init { require(id.isNotBlank()&&entryPoint.matches(Regex("[A-Za-z_][A-Za-z0-9_.]*"))&&apiVersion>0) } }
