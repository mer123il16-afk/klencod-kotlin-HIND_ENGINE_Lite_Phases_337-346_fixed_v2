package com.hindengine.editor

class HRenderDiagnostics {var drawCalls:Long=0;private set;var triangles:Long=0;private set;var uploadedBytes:Long=0;private set;fun beginFrame(){drawCalls=0;triangles=0;uploadedBytes=0};fun recordDraw(triangleCount:Int){require(triangleCount>=0);drawCalls++;triangles+=triangleCount};fun recordUpload(bytes:Long){require(bytes>=0);uploadedBytes+=bytes};fun snapshot()=Snapshot(drawCalls,triangles,uploadedBytes);data class Snapshot(val drawCalls:Long,val triangles:Long,val uploadedBytes:Long)}
