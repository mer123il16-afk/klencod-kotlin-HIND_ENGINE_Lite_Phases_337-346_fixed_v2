package com.hindengine.editor

/** CPU reference skinning implementation; GPU skinning can use the same joint/weight data. */
object HCpuSkinning {
 fun deform(bindPositions:FloatArray,joints:IntArray,weights:FloatArray,jointMatrices:Array<FloatArray>):FloatArray {require(bindPositions.size%3==0);val n=bindPositions.size/3;require(joints.size==n*4&&weights.size==n*4);require(jointMatrices.all{it.size==16});val out=FloatArray(bindPositions.size)
  for(v in 0 until n){var sum=0f;for(k in 0..3)sum+=weights[v*4+k].coerceAtLeast(0f);if(sum<=1e-8f){for(c in 0..2)out[v*3+c]=bindPositions[v*3+c];continue};for(k in 0..3){val w=weights[v*4+k].coerceAtLeast(0f)/sum;val ji=joints[v*4+k];if(w==0f)continue;require(ji in jointMatrices.indices);val m=jointMatrices[ji];val x=bindPositions[v*3];val y=bindPositions[v*3+1];val z=bindPositions[v*3+2];out[v*3]+=(m[0]*x+m[4]*y+m[8]*z+m[12])*w;out[v*3+1]+=(m[1]*x+m[5]*y+m[9]*z+m[13])*w;out[v*3+2]+=(m[2]*x+m[6]*y+m[10]*z+m[14])*w}}
  return out}
}
