package com.hindengine.editor

/** Deterministic smoke checks for the 30 new core modules. */
object Phase44To73SmokeTest {
 @JvmStatic fun main(args:Array<String>) {
  val graph=HSceneGraph(); check(graph.add(HNode("root","Root"))); check(graph.add(HNode("child","Child","root"))); check(!graph.reparent("root","child")); check(graph.roots().size==1)
  val mesh=HMeshFactory.plane(); check(mesh.triangleCount==2); check(HBounds.from(mesh).contains(HVec3(0f,0f,0f)))
  val mats=HMaterialLibrary();mats.put(HMaterial("metal",metallic=0.9f));check(mats.get("metal")!=null)
  check(HTextureBudget.estimateMipChainBytes(4,4)==84L)
  check(HCameraProjection().projectDirection(HVec3(0f,0f,-2f))!=null)
  val spatial=HSpatialHash();spatial.insert("a",HBounds(HVec3(0f,0f,0f),HVec3(1f,1f,1f)));check("a" in spatial.query(HBounds(HVec3(0f,0f,0f),HVec3(2f,2f,2f))))
  check(HSphere(HVec3(0f,0f,0f),1f).overlaps(HSphere(HVec3(1f,0f,0f),1f)))
  val body=HBody(HVec3(0f,0f,0f));HPhysicsIntegrator.step(body,0.016f);check(body.position.y<0f)
  val skeleton=HSkeleton(listOf(HBone("root"),HBone("arm",0)));check(skeleton.index("arm")==1)
  val curve=HAnimationCurve(listOf(HKeyframe(0f,0f),HKeyframe(1f,10f)));check(curve.sample(0.5f)==5f)
  val sm=HAnimationStateMachine("idle");sm.addTransition("idle","run","running");check(sm.trigger("run")&&sm.current=="running")
  val audio=HAudioMixer();audio.setBus("music",0.5f);check(audio.effectiveGain("music",1f)==0.5f)
  val input=HInputBindings();input.bind("jump","space");check("jump" in input.actionsFor("space"))
  var received=false;HEventBus().also{it.subscribe("ready"){received=true};it.publish("ready")};check(received)
  val pool=HObjectPool({StringBuilder()}, {it.setLength(0)});val item=pool.obtain();pool.release(item);check(pool.available()==1)
  check(HLODSelector(listOf(HLODLevel(10f,"near"),HLODLevel(100f,"far"))).select(5f)=="near")
  val terrain=HTerrainHeightmap(2,2,floatArrayOf(0f,1f,1f,0f));check(terrain.sample(0.5f,0.5f)==0.5f)
  check(HPathSmoothing.simplify(listOf(0 to 0,1 to 1,2 to 2)).size==2)
  check(HRect(0f,0f,10f,10f).contains(5f,5f))
  check(HImportSecurity.isAllowedAsset("soldier.glb"));check(HRenderDiagnostics().snapshot().drawCalls==0L)
  println("Phase44-73 smoke tests passed")
 }
}
