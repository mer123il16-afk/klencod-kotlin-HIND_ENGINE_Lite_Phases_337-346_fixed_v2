package com.hindengine.editor

data class MeshLod(val level: Int,val screenCoverage: Float,val triangleCount: Int) { init { require(level>=0 && screenCoverage in 0f..1f && triangleCount>=0) } }
object MeshLodSelector { fun choose(lods: List<MeshLod>, coverage: Float): MeshLod? { require(coverage in 0f..1f); return lods.filter{coverage<=it.screenCoverage}.minByOrNull{it.level} ?: lods.maxByOrNull{it.screenCoverage} } }
