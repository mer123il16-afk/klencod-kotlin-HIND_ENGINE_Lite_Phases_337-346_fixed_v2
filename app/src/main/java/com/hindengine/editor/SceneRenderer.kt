package com.hindengine.editor

import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.opengl.Matrix
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
import kotlin.math.cos
import kotlin.math.sin

class SceneRenderer : GLSurfaceView.Renderer {
    @Volatile var scene: SceneData? = null
    @Volatile var selectedObjectName: String? = null
    @Volatile private var meshAssets: Map<String, PreviewMesh> = emptyMap()
    private val meshBuffers = HashMap<String, FloatBuffer>()
    fun setMeshAssets(assets: Map<String, PreviewMesh>) { meshAssets = assets.toMap() }
    @Volatile var playMode: Boolean = false
    @Volatile var physicsEnabled: Boolean = true
    private val physicsPreview = PhysicsPreview()
    private var lastFrameNanos = 0L
    private var runtimeStartScene: SceneData? = null
    private lateinit var terrainBuffer: FloatBuffer
    private var terrainVertexCount = 0
    private var program = 0
    private var position = 0
    private var color = 0
    private var mvp = 0
    private var lightUniform = 0
    private val projection = FloatArray(16)
    private val view = FloatArray(16)
    private val model = FloatArray(16)
    private val mvpMatrix = FloatArray(16)
    @Volatile private var cameraYaw = 0.70f
    @Volatile private var cameraPitch = 0.48f
    @Volatile private var cameraDistance = 25f
    @Volatile private var targetX = 0f
    @Volatile private var targetY = 0f
    @Volatile private var targetZ = 0f

    fun orbitCamera(deltaX: Float, deltaY: Float) {
        cameraYaw += deltaX * 0.008f
        cameraPitch = (cameraPitch + deltaY * 0.008f).coerceIn(-1.35f, 1.35f)
    }
    fun zoomCamera(scale: Float) { cameraDistance = (cameraDistance / scale).coerceIn(3f, 100f) }
    fun resetCamera() { cameraYaw = 0.70f; cameraPitch = 0.48f; cameraDistance = 25f; targetX = 0f; targetY = 0f; targetZ = 0f }
    fun focusOn(x: Float, y: Float, z: Float) { targetX=x; targetY=y; targetZ=z; cameraDistance=(cameraDistance.coerceAtMost(12f)).coerceAtLeast(4f) }
    fun beginRuntime() { runtimeStartScene = scene; physicsPreview.reset(); lastFrameNanos = System.nanoTime(); playMode=true }
    fun endRuntime() { playMode=false; scene=runtimeStartScene ?: scene; runtimeStartScene=null; physicsPreview.reset(); lastFrameNanos=0L }
    fun setCameraPreset(preset: String) {
        when (preset) {
            "top" -> { cameraPitch = 1.35f; cameraYaw = 0f }
            "front" -> { cameraPitch = 0.08f; cameraYaw = 0f }
            "side" -> { cameraPitch = 0.08f; cameraYaw = 1.57f }
        }
    }
    private lateinit var cube: FloatBuffer
    private val vertices = floatArrayOf(
        -0.5f,-0.5f,-0.5f, 0.5f,-0.5f,-0.5f, 0.5f,0.5f,-0.5f, -0.5f,-0.5f,-0.5f, 0.5f,0.5f,-0.5f, -0.5f,0.5f,-0.5f,
        -0.5f,-0.5f,0.5f, 0.5f,-0.5f,0.5f, 0.5f,0.5f,0.5f, -0.5f,-0.5f,0.5f, 0.5f,0.5f,0.5f, -0.5f,0.5f,0.5f,
        -0.5f,-0.5f,-0.5f, -0.5f,0.5f,-0.5f, -0.5f,0.5f,0.5f, -0.5f,-0.5f,-0.5f, -0.5f,0.5f,0.5f, -0.5f,-0.5f,0.5f,
        0.5f,-0.5f,-0.5f, 0.5f,0.5f,-0.5f, 0.5f,0.5f,0.5f, 0.5f,-0.5f,-0.5f, 0.5f,0.5f,0.5f, 0.5f,-0.5f,0.5f,
        -0.5f,-0.5f,-0.5f, -0.5f,-0.5f,0.5f, 0.5f,-0.5f,0.5f, -0.5f,-0.5f,-0.5f, 0.5f,-0.5f,0.5f, 0.5f,-0.5f,-0.5f,
        -0.5f,0.5f,-0.5f, -0.5f,0.5f,0.5f, 0.5f,0.5f,0.5f, -0.5f,0.5f,-0.5f, 0.5f,0.5f,0.5f, 0.5f,0.5f,-0.5f
    )
    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES20.glEnable(GLES20.GL_DEPTH_TEST)
        cube = ByteBuffer.allocateDirect(vertices.size * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().apply { put(vertices); position(0) }
        val vs = "attribute vec3 aPosition; uniform mat4 uMvp; void main(){ gl_Position=uMvp*vec4(aPosition,1.0); }"
        val fs = "precision mediump float; uniform vec4 uColor; uniform float uLight; void main(){ gl_FragColor=vec4(uColor.rgb*uLight,uColor.a); }"
        program = GLES20.glCreateProgram().also { p ->
            val v = shader(GLES20.GL_VERTEX_SHADER, vs); val f = shader(GLES20.GL_FRAGMENT_SHADER, fs)
            GLES20.glAttachShader(p,v); GLES20.glAttachShader(p,f); GLES20.glLinkProgram(p)
            val status = IntArray(1); GLES20.glGetProgramiv(p,GLES20.GL_LINK_STATUS,status,0)
            check(status[0] == GLES20.GL_TRUE) { GLES20.glGetProgramInfoLog(p) }
        }
        position = GLES20.glGetAttribLocation(program,"aPosition"); color = GLES20.glGetUniformLocation(program,"uColor"); mvp = GLES20.glGetUniformLocation(program,"uMvp"); lightUniform = GLES20.glGetUniformLocation(program,"uLight")
        val terrain = buildTerrain(32, 32)
        terrainBuffer = ByteBuffer.allocateDirect(terrain.size * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().apply { put(terrain); position(0) }
        terrainVertexCount = terrain.size / 3
        updateCamera()
    }
    private fun buildTerrain(segmentsX: Int, segmentsZ: Int): FloatArray {
        val out = ArrayList<Float>((segmentsX * segmentsZ * 6 * 3))
        fun height(x: Float, z: Float) = (sin(x * 0.34f) * cos(z * 0.27f) * 0.65f) + (sin((x+z)*0.16f)*0.22f)
        for (z in 0 until segmentsZ) for (x in 0 until segmentsX) {
            val x0=x-segmentsX/2f; val x1=x0+1f; val z0=z-segmentsZ/2f; val z1=z0+1f
            val a=floatArrayOf(x0,height(x0,z0),z0); val b=floatArrayOf(x1,height(x1,z0),z0); val c=floatArrayOf(x1,height(x1,z1),z1); val d=floatArrayOf(x0,height(x0,z1),z1)
            listOf(a,b,c,a,c,d).forEach { v -> out.add(v[0]); out.add(v[1]); out.add(v[2]) }
        }
        return out.toFloatArray()
    }
    private fun shader(type: Int, source: String): Int = GLES20.glCreateShader(type).also { s -> GLES20.glShaderSource(s,source); GLES20.glCompileShader(s); val ok=IntArray(1); GLES20.glGetShaderiv(s,GLES20.GL_COMPILE_STATUS,ok,0); check(ok[0]==GLES20.GL_TRUE){GLES20.glGetShaderInfoLog(s)} }
    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) { GLES20.glViewport(0,0,width,height); Matrix.perspectiveM(projection,0,55f,width.toFloat()/height.coerceAtLeast(1),0.1f,500f) }
    override fun onDrawFrame(gl: GL10?) {
        updateCamera()
        meshBuffers.keys.retainAll(meshAssets.keys)
        var s=scene
        if (playMode && physicsEnabled && s != null) {
            val now=System.nanoTime(); val dt=if(lastFrameNanos==0L) 0f else (now-lastFrameNanos)/1_000_000_000f
            lastFrameNanos=now
            s=physicsPreview.step(s,dt); scene=s
        }
        val c=s?.clear ?: floatArrayOf(0.035f,0.045f,0.065f,1f)
        GLES20.glClearColor(c[0],c[1],c[2],c[3]); GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT or GLES20.GL_DEPTH_BUFFER_BIT)
        GLES20.glUseProgram(program)
        val directional = s?.objects?.filter { it.components.contains("DirectionalLight") }?.maxOfOrNull { it.lightIntensity } ?: 0.7f
        val lightFactor = (0.30f + directional.coerceIn(0f,1f)*0.70f).coerceIn(0.2f,1.25f)
        GLES20.glUniform1f(lightUniform, lightFactor)
        cube.position(0); GLES20.glEnableVertexAttribArray(position); GLES20.glVertexAttribPointer(position,3,GLES20.GL_FLOAT,false,0,cube)
        drawCube(0f,-0.6f,0f,30f,0.2f,30f, floatArrayOf(0.42f,0.35f,0.24f,1f))
        s?.objects?.filter { it.name != "DesertGround" }?.take(150)?.forEach { o ->
            val imported = o.assetPath?.let { meshAssets[it] }
            if (imported != null) drawImportedMesh(imported, o)
            else if (o.components.contains("Terrain")) drawTerrain(o)
            else {
                val hue = if (o.name == selectedObjectName) floatArrayOf(1.0f,0.48f,0.08f,1f) else parseColor(o.colorHex)
                val pulse = if (playMode && o.name.contains("Player",true)) (kotlin.math.sin(System.nanoTime()/350_000_000.0).toFloat()*0.18f) else 0f
                drawCube(o.x,o.y+0.6f+pulse,o.z, o.sx.coerceIn(0.2f,5f),o.sy.coerceIn(0.2f,5f),o.sz.coerceIn(0.2f,5f),hue,o.rx,o.ry + if(playMode) pulse*25f else 0f,o.rz)
            }
        }
        GLES20.glDisableVertexAttribArray(position)
    }


    private fun parseColor(hex: String): FloatArray {
        return try { val c=android.graphics.Color.parseColor(hex); floatArrayOf(android.graphics.Color.red(c)/255f,android.graphics.Color.green(c)/255f,android.graphics.Color.blue(c)/255f,1f) }
        catch (_: Throwable) { floatArrayOf(0.72f,0.72f,0.76f,1f) }
    }

    private fun drawTerrain(o: SceneObject) {
        Matrix.setIdentityM(model,0); Matrix.translateM(model,0,o.x,o.y,o.z); Matrix.scaleM(model,0,o.sx.coerceAtLeast(0.1f),o.sy.coerceAtLeast(0.1f),o.sz.coerceAtLeast(0.1f))
        Matrix.multiplyMM(mvpMatrix,0,view,0,model,0); Matrix.multiplyMM(mvpMatrix,0,projection,0,mvpMatrix,0)
        GLES20.glUniformMatrix4fv(mvp,1,false,mvpMatrix,0); GLES20.glUniform4f(color,0.30f,0.39f,0.20f,1f)
        GLES20.glVertexAttribPointer(position,3,GLES20.GL_FLOAT,false,0,terrainBuffer)
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES,0,terrainVertexCount)
        cube.position(0); GLES20.glVertexAttribPointer(position,3,GLES20.GL_FLOAT,false,0,cube)
    }

    private fun updateCamera() {
        val cp = cos(cameraPitch)
        val eyeX = targetX + cameraDistance * cp * sin(cameraYaw)
        val eyeY = targetY + cameraDistance * sin(cameraPitch)
        val eyeZ = targetZ + cameraDistance * cp * cos(cameraYaw)
        Matrix.setLookAtM(view, 0, eyeX, eyeY, eyeZ, targetX, targetY, targetZ, 0f, 1f, 0f)
    }

    private fun drawImportedMesh(mesh: PreviewMesh, obj: SceneObject) {
        val key = obj.assetPath ?: mesh.sourceName
        var data = meshBuffers[key]
        if (data == null) {
            data = ByteBuffer.allocateDirect(mesh.vertices.size * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().apply { put(mesh.vertices); position(0) }
            meshBuffers[key] = data
        }
        data.position(0)
        Matrix.setIdentityM(model, 0)
        Matrix.translateM(model, 0, obj.x, obj.y, obj.z)
        Matrix.rotateM(model, 0, obj.rz, 0f, 0f, 1f)
        Matrix.rotateM(model, 0, obj.ry, 0f, 1f, 0f)
        Matrix.rotateM(model, 0, obj.rx, 1f, 0f, 0f)
        Matrix.scaleM(model, 0, obj.sx, obj.sy, obj.sz)
        Matrix.multiplyMM(mvpMatrix, 0, view, 0, model, 0)
        Matrix.multiplyMM(mvpMatrix, 0, projection, 0, mvpMatrix, 0)
        GLES20.glUniformMatrix4fv(mvp, 1, false, mvpMatrix, 0)
        val tint = if (obj.name == selectedObjectName) floatArrayOf(1f,0.48f,0.08f,1f) else parseColor(obj.colorHex)
        GLES20.glUniform4fv(color, 1, tint, 0)
        GLES20.glVertexAttribPointer(position, 3, GLES20.GL_FLOAT, false, 0, data)
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, mesh.vertices.size / 3)
        cube.position(0)
        GLES20.glVertexAttribPointer(position, 3, GLES20.GL_FLOAT, false, 0, cube)
    }

    private fun drawCube(x:Float,y:Float,z:Float,sx:Float,sy:Float,sz:Float,rgba:FloatArray,rx:Float=0f,ry:Float=0f,rz:Float=0f) {
        Matrix.setIdentityM(model,0); Matrix.translateM(model,0,x,y,z); Matrix.rotateM(model,0,rz,0f,0f,1f); Matrix.rotateM(model,0,ry,0f,1f,0f); Matrix.rotateM(model,0,rx,1f,0f,0f); Matrix.scaleM(model,0,sx,sy,sz)
        Matrix.multiplyMM(mvpMatrix,0,view,0,model,0); Matrix.multiplyMM(mvpMatrix,0,projection,0,mvpMatrix,0)
        GLES20.glUniformMatrix4fv(mvp,1,false,mvpMatrix,0); GLES20.glUniform4fv(color,1,rgba,0); GLES20.glDrawArrays(GLES20.GL_TRIANGLES,0,36)
    }
}
