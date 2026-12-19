package com.hindengine.editor

data class HBuildIssue(val level:String,val code:String,val message:String)
data class HBuildInput(val appId:String,val versionCode:Int,val minSdk:Int,val targetSdk:Int,val sceneCount:Int,val missingAssets:List<String> = emptyList(),val invalidScripts:List<String> = emptyList())
object HBuildValidator {fun validate(i:HBuildInput):List<HBuildIssue>{val r=mutableListOf<HBuildIssue>();if(!Regex("[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z][A-Za-z0-9_]*)+").matches(i.appId))r+=HBuildIssue("error","APP_ID","Application ID is invalid");if(i.versionCode<1)r+=HBuildIssue("error","VERSION","versionCode must be positive");if(i.minSdk<23||i.targetSdk<i.minSdk)r+=HBuildIssue("error","SDK","SDK range is invalid");if(i.sceneCount<1)r+=HBuildIssue("error","SCENE","No scenes included");i.missingAssets.forEach{r+=HBuildIssue("error","ASSET_MISSING",it)};i.invalidScripts.forEach{r+=HBuildIssue("error","SCRIPT_INVALID",it)};return r}}
