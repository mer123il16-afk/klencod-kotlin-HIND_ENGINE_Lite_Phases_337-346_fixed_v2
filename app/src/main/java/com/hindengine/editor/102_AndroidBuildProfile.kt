package com.hindengine.editor

data class HAndroidBuildProfile(val appId:String,val versionCode:Int,val versionName:String,val minSdk:Int=26,val targetSdk:Int=34,val abiFilters:Set<String> = setOf("arm64-v8a","armeabi-v7a"),val minify:Boolean=false,val debugSymbols:Boolean=true){init{require(appId.isNotBlank()&&versionCode>0&&versionName.isNotBlank());require(minSdk>=23&&targetSdk>=minSdk);require(abiFilters.all{it in setOf("arm64-v8a","armeabi-v7a","x86_64")})}
 fun gradleSnippet():String="""defaultConfig { applicationId = \"$appId\"; versionCode = $versionCode; versionName = \"$versionName\"; minSdk = $minSdk; targetSdk = $targetSdk; ndk { abiFilters += listOf(${abiFilters.sorted().joinToString(",") { "\"$it\"" }}) } }"""
}
