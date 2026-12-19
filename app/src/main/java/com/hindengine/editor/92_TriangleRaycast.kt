package com.hindengine.editor

/** Moller-Trumbore ray/triangle intersection. */
object HTriangleRaycast {fun hit(ray:HRay,a:HVec3,b:HVec3,c:HVec3,maxDistance:Float=Float.POSITIVE_INFINITY):Float?{val e1=b-a;val e2=c-a;val p=ray.direction.cross(e2);val det=e1.dot(p);if(kotlin.math.abs(det)<1e-7f)return null;val inv=1f/det;val tvec=ray.origin-a;val u=tvec.dot(p)*inv;if(u<0f||u>1f)return null;val q=tvec.cross(e1);val v=ray.direction.dot(q)*inv;if(v<0f||u+v>1f)return null;val t=e2.dot(q)*inv;return t.takeIf{it>=0f&&it<=maxDistance}}
}
