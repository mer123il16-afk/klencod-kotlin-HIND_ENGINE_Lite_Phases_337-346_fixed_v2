package com.hindengine.editor

data class CollisionFilter(val layer:Int,val mask:Int) { init { require(layer in 0..31&&mask>=0) }; fun canCollide(other:CollisionFilter)=((mask and (1 shl other.layer))!=0)&&((other.mask and (1 shl layer))!=0) }
