package com.hindengine.editor

data class Plane4(val x:Float,val y:Float,val z:Float,val d:Float) { fun distance(px:Float,py:Float,pz:Float)=x*px+y*py+z*pz+d }
object CameraFrustum { fun sphereVisible(planes:List<Plane4>,sphere:SphereBounds)=planes.all{it.distance(sphere.x,sphere.y,sphere.z)>=-sphere.radius} }
