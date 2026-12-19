package com.hindengine.editor

data class HSphere(val center:HVec3,val radius:Float){init{require(radius>=0)};fun overlaps(other:HSphere):Boolean {val d=center-other.center;val r=radius+other.radius;return d.dot(d)<=r*r};fun contains(p:HVec3)=(center-p).dot(center-p)<=radius*radius}
