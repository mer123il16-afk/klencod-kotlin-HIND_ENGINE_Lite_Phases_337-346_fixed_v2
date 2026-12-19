package com.hindengine.editor

data class HVertexWeights(val joints:IntArray,val weights:FloatArray){init{require(joints.size==weights.size&&joints.size in 1..8);require(weights.all{it>=0f&&it.isFinite()});require(joints.all{it>=0});require(weights.sum()>0f)};fun normalized():FloatArray{val s=weights.sum();return FloatArray(weights.size){weights[it]/s}}}
