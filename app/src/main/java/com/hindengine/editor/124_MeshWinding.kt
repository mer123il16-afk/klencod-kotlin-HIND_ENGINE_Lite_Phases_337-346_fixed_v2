package com.hindengine.editor

object MeshWinding { fun reverse(indices: IntArray): IntArray { require(indices.size%3==0); val out=indices.copyOf(); for(i in out.indices step 3){ val t=out[i+1]; out[i+1]=out[i+2]; out[i+2]=t }; return out } }
