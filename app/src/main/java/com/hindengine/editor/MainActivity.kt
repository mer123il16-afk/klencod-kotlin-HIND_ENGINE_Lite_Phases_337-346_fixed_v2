package com.hindengine.editor

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.opengl.GLSurfaceView
import android.view.Gravity
import android.view.MotionEvent
import kotlin.math.hypot
import android.text.InputType
import android.widget.*
import java.io.File

class MainActivity : Activity() {
    private lateinit var renderer: SceneRenderer
    private lateinit var status: TextView
    private lateinit var hierarchy: LinearLayout
    private lateinit var inspector: TextView
    private lateinit var sceneView: GLSurfaceView
    private var selectedObject: SceneObject? = null
    private var currentProject: File? = null
    private var currentScene: SceneData? = null
    private var currentSceneFile: File? = null
    private val history = SceneHistory()
    private var gizmoMode = "orbit"
    private val pickZip = 41
    private val pickGlb = 42
    private val pickExternalZip = 43
    private val pickAudio = 44
    private var audioPlayer: android.media.MediaPlayer? = null
    private val uiElements = mutableListOf<UiElement>()
    private var runtimePlayerState = CharacterState()
    private val characterMotor = CharacterMotor()
    private val collisionWorld = CollisionWorld()
    private val followCamera = FollowCamera()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(9,11,16)
        val root = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setBackgroundColor(0xFF0B0E14.toInt()); setPadding(16,16,16,12) }
        val header = TextView(this).apply { text="HIND ENGINE  •  10.4.0"; textSize=22f; setTextColor(0xFFF2F4F8.toInt()); setPadding(4,8,4,12) }
        root.addView(header)
        root.addView(button("إنشاء مشروع جديد") { createNewProject() }, LinearLayout.LayoutParams(-1,48).apply { bottomMargin=7 })
        val actions=LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL }
        actions.addView(button("استيراد مشروع ZIP") { openZip() }, LinearLayout.LayoutParams(0,52,1f))
        actions.addView(button("فتح مشهد") { openScenePicker() }, LinearLayout.LayoutParams(0,52,1f).apply { leftMargin=8 })
        root.addView(button("استيراد / استرداد لعبة خارجية") { openExternalProject() }, LinearLayout.LayoutParams(-1,48).apply { topMargin=7 })
        root.addView(actions)
        val assetActions=LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL }
        assetActions.addView(button("استيراد نموذج GLB") { openGlb() }, LinearLayout.LayoutParams(0,48,1f))
        assetActions.addView(button("مكتبة الأصول") { showAssets() }, LinearLayout.LayoutParams(0,48,1f).apply { leftMargin=8 })
        root.addView(assetActions)
        status=TextView(this).apply { text="لم يتم فتح مشروع بعد. استورد مشروع HIND أو أرشيف لعبة خارجية ZIP."; textSize=13f; setTextColor(0xFFB9C0CC.toInt()); setPadding(4,12,4,12) }
        root.addView(status)
        val previewTitle=TextView(this).apply { text="SCENE VIEW  •  معاينة ثلاثية الأبعاد"; setTextColor(0xFFF28C28.toInt()); textSize=13f; setPadding(4,6,4,6) }
        root.addView(previewTitle)
        sceneView=GLSurfaceView(this).apply { setEGLContextClientVersion(2); renderer=SceneRenderer(); setRenderer(renderer); renderMode=GLSurfaceView.RENDERMODE_CONTINUOUSLY }
        installViewportGestures(sceneView)
        root.addView(sceneView,LinearLayout.LayoutParams(-1,(260 * resources.displayMetrics.density).toInt()))
        val cameraBar = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        cameraBar.addView(button("Front") { renderer.setCameraPreset("front") }, LinearLayout.LayoutParams(0,42,1f))
        cameraBar.addView(button("Top") { renderer.setCameraPreset("top") }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=5 })
        cameraBar.addView(button("Side") { renderer.setCameraPreset("side") }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=5 })
        cameraBar.addView(button("Reset") { renderer.resetCamera() }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=5 })
        root.addView(cameraBar)
        val toolsBar = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        toolsBar.addView(button("Scene") { gizmoMode="orbit"; status.text="وضع تحريك الكاميرا" }, LinearLayout.LayoutParams(0,42,1f))
        toolsBar.addView(button("Move") { gizmoMode="move"; status.text="اسحب داخل المشهد لتحريك العنصر المحدد" }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=4 })
        toolsBar.addView(button("Rotate") { gizmoMode="rotate"; status.text="اسحب داخل المشهد لتدوير العنصر المحدد" }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=4 })
        toolsBar.addView(button("Scale") { gizmoMode="scale"; status.text="اسحب داخل المشهد لتغيير حجم العنصر المحدد" }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=4 })
        root.addView(toolsBar)
        val hTitle=TextView(this).apply { text="HIERARCHY / عناصر المشهد"; textSize=13f; setTextColor(0xFFF28C28.toInt()); setPadding(4,10,4,6) }
        root.addView(hTitle)
        val scroll=ScrollView(this); hierarchy=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL }; scroll.addView(hierarchy)
        root.addView(scroll,LinearLayout.LayoutParams(-1,(120 * resources.displayMetrics.density).toInt()))
        val inspectorTitle=TextView(this).apply { text="INSPECTOR / خصائص العنصر"; textSize=13f; setTextColor(0xFFF28C28.toInt()); setPadding(4,10,4,4) }
        root.addView(inspectorTitle)
        inspector=TextView(this).apply { text="حدد عنصراً من Hierarchy لعرض خصائصه"; textSize=12f; setTextColor(0xFFD8DDE6.toInt()); setPadding(8,6,8,8) }
        root.addView(inspector)
        val objectActions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        objectActions.addView(button("+ Cube") { addSceneCube() }, LinearLayout.LayoutParams(0,44,1f))
        objectActions.addView(button("Duplicate") { duplicateSelected() }, LinearLayout.LayoutParams(0,44,1f).apply { leftMargin=5 })
        objectActions.addView(button("Delete") { deleteSelected() }, LinearLayout.LayoutParams(0,44,1f).apply { leftMargin=5 })
        root.addView(objectActions)
        val authoringBar=LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL }
        authoringBar.addView(button("Material") { editSelectedMaterial() }, LinearLayout.LayoutParams(0,42,1f))
        authoringBar.addView(button("Focus") { focusSelected() }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=4 })
        authoringBar.addView(button("Light Power") { editSelectedLight() }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=4 })
        authoringBar.addView(button("Physics") { editSelectedPhysics() }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=4 })
        root.addView(authoringBar)
        val inspectorActions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        inspectorActions.addView(button("تعديل Transform") { editSelectedTransform() }, LinearLayout.LayoutParams(0,48,1f))
        inspectorActions.addView(button("حفظ المشهد") { saveCurrentScene() }, LinearLayout.LayoutParams(0,48,1f).apply { leftMargin=8 })
        root.addView(inspectorActions)
        val systemsBar = LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL }
        systemsBar.addView(button("Components") { manageComponents() }, LinearLayout.LayoutParams(0,44,1f))
        systemsBar.addView(button("+ Terrain") { addTerrain() }, LinearLayout.LayoutParams(0,44,1f).apply { leftMargin=4 })
        systemsBar.addView(button("Play / Stop") { togglePlay() }, LinearLayout.LayoutParams(0,44,1f).apply { leftMargin=4 })
        root.addView(systemsBar)
        val creationBar = LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL }
        creationBar.addView(button("Animation") { openAnimationEditor() }, LinearLayout.LayoutParams(0,44,1f))
        creationBar.addView(button("Audio") { openAudioLibrary() }, LinearLayout.LayoutParams(0,44,1f).apply { leftMargin=4 })
        creationBar.addView(button("UI Canvas") { openUiCanvasEditor() }, LinearLayout.LayoutParams(0,44,1f).apply { leftMargin=4 })
        creationBar.addView(button("Visual Script") { openVisualScriptEditor() }, LinearLayout.LayoutParams(0,44,1f).apply { leftMargin=4 })
        root.addView(creationBar)
        val utilityBar = LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL }
        utilityBar.addView(button("Undo") { undoScene() }, LinearLayout.LayoutParams(0,42,1f))
        utilityBar.addView(button("Redo") { redoScene() }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=4 })
        utilityBar.addView(button("Validate") { validateScene() }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=4 })
        utilityBar.addView(button("Project Audit") { runProjectAudit() }, LinearLayout.LayoutParams(0,42,1f).apply { leftMargin=4 })
        root.addView(utilityBar)
        val runtimeBar = LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL }
        runtimeBar.addView(button("Runtime Save / Load") { openRuntimeTools() }, LinearLayout.LayoutParams(0,44,1f))
        runtimeBar.addView(button("Character Test") { runCharacterTest() }, LinearLayout.LayoutParams(0,44,1f).apply { leftMargin=5 })
        runtimeBar.addView(button("Collision Scan") { scanCollisions() }, LinearLayout.LayoutParams(0,44,1f).apply { leftMargin=5 })
        root.addView(runtimeBar)
        val pageScroll = ScrollView(this).apply { isFillViewport = true; addView(root) }
        setContentView(pageScroll)
    }


    private fun installViewportGestures(view: GLSurfaceView) {
        var lastX = 0f
        var lastY = 0f
        var lastSpan = 0f
        view.setOnTouchListener { _, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> { lastX = event.x; lastY = event.y; if (gizmoMode != "orbit" && selectedObject != null) history.push(currentScene); true }
                MotionEvent.ACTION_POINTER_DOWN -> { lastSpan = pointerSpan(event); true }
                MotionEvent.ACTION_MOVE -> {
                    if (event.pointerCount >= 2) {
                        val span = pointerSpan(event)
                        if (lastSpan > 0f && span > 0f) renderer.zoomCamera(span / lastSpan)
                        lastSpan = span
                    } else {
                        val dx = event.x - lastX
                        val dy = event.y - lastY
                        if (gizmoMode == "orbit" || selectedObject == null) renderer.orbitCamera(dx, dy)
                        else applyGizmoDrag(dx, dy)
                        lastX = event.x; lastY = event.y
                    }
                    true
                }
                MotionEvent.ACTION_POINTER_UP -> { lastSpan = 0f; true }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> { lastSpan = 0f; true }
                else -> true
            }
        }
    }

    private fun pointerSpan(event: MotionEvent): Float {
        if (event.pointerCount < 2) return 0f
        val dx = event.getX(0) - event.getX(1)
        val dy = event.getY(0) - event.getY(1)
        return hypot(dx, dy)
    }

    private fun button(label:String, action:()->Unit)=Button(this).apply { text=label; isAllCaps=false; textSize=12f; setTextColor(0xFFFFFFFF.toInt()); setBackgroundColor(0xFF173B68.toInt()); setOnClickListener { action() } }
    private fun createNewProject() {
        try {
            val projects = File(filesDir, "projects")
            check(projects.exists() || projects.mkdirs()) { "تعذر إنشاء مجلد المشاريع" }
            var project = File(projects, "HIND_Project")
            var index = 2
            while (project.exists()) { project = File(projects, "HIND_Project_$index"); index++ }
            check(project.mkdirs()) { "تعذر إنشاء المشروع" }
            listOf("scenes", "Assets/Models", "Assets/Textures", "Scripts", "Materials", "Animations", "Audio", "UI", "Build").forEach {
                val dir = File(project, it); check(dir.exists() || dir.mkdirs()) { "تعذر إنشاء $it" }
            }
            File(project, "project.json").writeText(org.json.JSONObject()
                .put("format", "hind-project").put("version", 1).put("name", project.name)
                .put("engine", "HIND ENGINE").put("startup_scene", "scenes/Main.hscene").toString(2))
            val sceneFile = File(project, "scenes/Main.hscene")
            sceneFile.writeText(org.json.JSONObject().put("scene_format", "hind-scene-description")
                .put("scene", org.json.JSONObject().put("name", "Main").put("environment", org.json.JSONObject().put("clear_color", org.json.JSONArray().put(0.035).put(0.045).put(0.065).put(1.0))))
                .put("objects", org.json.JSONArray()).toString(2))
            currentProject = project
            loadScene(sceneFile)
            status.text = "تم إنشاء مشروع HIND جديد: ${project.name}. أضف مجسماتك وابدأ بناء المشهد."
        } catch (t: Throwable) { status.text = "فشل إنشاء المشروع: ${t.message}" }
    }

    private fun loadSceneAssets(scene: SceneData, project: File) {
        renderer.setMeshAssets(rendererMeshAssets(scene, project))
    }

    private fun attachImportedModel(file: File, mesh: PreviewMesh, assignToSelected: Boolean = false) {
        val project = currentProject ?: error("لا يوجد مشروع مفتوح")
        var scene = currentScene ?: error("أنشئ أو افتح مشهداً أولاً")
        val relative = SceneAssetReference.normalize(file.relativeTo(project).path.replace(File.separatorChar, '/'))
        history.push(scene)
        if (assignToSelected && selectedObject != null) {
            val selected = selectedObject!!
            val updated = selected.copy(assetPath = relative, components = (selected.components + "MeshRenderer").distinct())
            scene = scene.copy(objects = scene.objects.map { if (it.name == selected.name) updated else it })
            selectedObject = updated
        } else {
            val stem = file.nameWithoutExtension.ifBlank { "ImportedModel" }
            var name = stem; var n = 2
            while (scene.objects.any { it.name == name }) { name = "${stem}_$n"; n++ }
            val obj = SceneObject(name, 0f, 0.5f, 0f, 0.25f, 0.25f, 0.25f,
                listOf("Transform", "MeshRenderer", "BoxCollider"), assetPath = relative)
            scene = scene.copy(objects = scene.objects + obj)
            selectedObject = obj
        }
        currentScene = scene
        renderer.scene = scene
        val assets = rendererMeshAssets(scene, project).toMutableMap()
        assets[relative] = mesh
        renderer.setMeshAssets(assets)
        selectedObject?.let { renderer.selectedObjectName = it.name; renderInspector(it) }
        refreshHierarchy()
        currentSceneFile?.let { SceneLoader.saveTransforms(it, scene) }
        status.text = "تم إدخال ${file.name} كعنصر حقيقي داخل المشهد. احفظ المشهد لتثبيت التغييرات."
    }

    private fun rendererMeshAssets(scene: SceneData, project: File): Map<String, PreviewMesh> {
        val loaded = linkedMapOf<String, PreviewMesh>()
        var decodedBytes = 0L
        val budget = 32L * 1024L * 1024L // keep the decoded CPU mesh cache bounded on 4GB phones
        scene.objects.mapNotNull { it.assetPath }.distinct().forEach { relative ->
            try {
                val file = SceneAssetReference.resolve(project, relative)
                if (file.isFile) {
                    val mesh = GlbMeshLoader.load(file)
                    val estimate = mesh.vertices.size.toLong() * 4L
                    if (decodedBytes + estimate <= budget) {
                        loaded[relative] = mesh
                        decodedBytes += estimate
                    } else status.text = "تجاوزت أصول المشهد ميزانية الذاكرة 32MB؛ تم تأجيل تحميل $relative"
                }
            } catch (t: Throwable) { status.text = "تعذر تحميل $relative: ${t.message}" }
        }
        return loaded
    }

    private fun openZip(){ val i=Intent(Intent.ACTION_OPEN_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type="application/zip" }; startActivityForResult(i,pickZip) }
    private fun openExternalProject(){
        val i=Intent(Intent.ACTION_OPEN_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type="application/zip"; addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) }
        startActivityForResult(i,pickExternalZip)
    }
    private fun openGlb(){
        if (currentProject == null) { status.text="أنشئ مشروعاً أو استورد مشروع HIND أولاً"; return }
        if (currentScene == null) { status.text="افتح أو أنشئ مشهداً أولاً"; return }
        val i=Intent(Intent.ACTION_OPEN_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type="model/gltf-binary"; addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) }
        startActivityForResult(i,pickGlb)
    }

    @Deprecated("Legacy result API kept for broad Android compatibility")
    override fun onActivityResult(requestCode:Int,resultCode:Int,data:Intent?){
        super.onActivityResult(requestCode,resultCode,data)
        if(resultCode!=RESULT_OK) return
        val uri=data?.data ?: return
        when(requestCode){
            pickAudio -> try {
                val project=currentProject ?: error("استورد مشروعاً أولاً")
                val name=uri.lastPathSegment?.substringAfterLast('/') ?: "audio_asset.ogg"
                val input=contentResolver.openInputStream(uri) ?: error("تعذر فتح ملف الصوت")
                val file=AudioAssetSystem.import(name,input,project)
                status.text="تم استيراد الصوت: ${file.name} • ${file.length()} bytes"
                playAudio(file)
            } catch(t:Throwable) { status.text="فشل استيراد الصوت: ${t.message}" }
            pickZip -> try {
                val result=ProjectImporter.importZip(this,uri); currentProject=result.projectDir
                status.text="تم استيراد ${result.projectName} • ${result.files} مدخلات"
                if(result.warnings.isNotEmpty()) status.text="${status.text}\n${result.warnings.joinToString("\n")}"
                val f=File(result.projectDir,"scenes/${result.startScene}.hscene")
                if(f.isFile) loadScene(f) else showFilesOnly()
            } catch(t:Throwable){ status.text="فشل الاستيراد: ${t.message}" }
            pickExternalZip -> try {
                val report = ExternalProjectImporter.importZip(this, uri)
                currentProject = report.convertedProject
                currentScene = null; currentSceneFile = null; selectedObject = null
                renderer.scene = null; renderer.setMeshAssets(emptyMap()); renderer.selectedObjectName = null; renderer.resetCamera()
                showFilesOnly()
                val details = "تم استيراد ملفات اللعبة الأصلية وحفظها كما هي\nالمحرك المكتشف: ${report.detectedEngine}\nالملفات: ${report.fileCount}\nGLB: ${report.glb} • GLTF: ${report.gltf} • OBJ: ${report.obj}\nملفات المشاهد الأصلية: ${report.scenes} • السكربتات: ${report.scripts}\nنماذج أضيفت كمراجع إلى مشهد HIND: ${report.convertibleModels}\nمشروع HIND الجديد: ${report.convertedProject.name}"
                status.text = details + if (report.warnings.isEmpty()) "" else "\n\nتنبيهات:\n${report.warnings.joinToString("\n")}"
                android.app.AlertDialog.Builder(this).setTitle("تقرير استيراد وتحويل أولي").setMessage(status.text).setPositiveButton("فتح المشهد المبدئي") { _, _ -> loadScene(report.starterScene) }.setNegativeButton("عرض الملفات", null).show()
            } catch(t:Throwable) { status.text="فشل استيراد اللعبة: ${t.message}" }
            pickGlb -> try {
                val project=currentProject ?: error("لا يوجد مشروع مفتوح")
                currentScene ?: error("أنشئ مشروعاً أو افتح مشهداً أولاً")
                val result=AssetDatabase.importGlb(this,project,uri)
                val mesh = GlbMeshLoader.load(result.file)
                attachImportedModel(result.file, mesh)
                status.text="تم استيراد ${result.file.name} وإضافته إلى المشهد\nMeshes: ${result.info.meshCount} • Primitives: ${mesh.primitiveCount} • Vertices: ${result.info.vertexCount}"
            } catch(t:Throwable){ status.text="فشل استيراد GLB: ${t.message}" }
        }
    }

    private fun openAnimationEditor() {
        val project=currentProject ?: run { status.text="استورد مشروعاً أولاً"; return }
        val target=selectedObject ?: run { status.text="حدد العنصر الذي تريد تحريكه"; return }
        val durationInput=EditText(this).apply { setText("2.0"); inputType=InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL; setTextColor(0xFFFFFFFF.toInt()) }
        val distanceInput=EditText(this).apply { setText("3.0"); inputType=InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL or InputType.TYPE_NUMBER_FLAG_SIGNED; setTextColor(0xFFFFFFFF.toInt()) }
        val panel=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(32,8,32,0); addView(TextView(this@MainActivity).apply{text="مدة الحركة بالثواني"}); addView(durationInput); addView(TextView(this@MainActivity).apply{text="إزاحة X"}); addView(distanceInput) }
        android.app.AlertDialog.Builder(this).setTitle("Animation • ${target.name}").setView(panel).setPositiveButton("إنشاء وحفظ") { _,_ ->
            val duration=durationInput.text.toString().toFloatOrNull(); val distance=distanceInput.text.toString().toFloatOrNull()
            if(duration==null || distance==null){ status.text="أدخل أرقاماً صحيحة"; return@setPositiveButton }
            val clip=AnimationClip("${target.name}_Move",target.name,duration,listOf(TransformKey(0f,target.x,target.y,target.z,target.rx,target.ry,target.rz),TransformKey(duration,target.x+distance,target.y,target.z,target.rx,target.ry,target.rz)))
            try { val file=File(project,"Animations/${clip.name}.hanim"); AnimationSystem.save(file,clip); val mid=AnimationSystem.evaluate(clip,duration/2f); status.text="تم حفظ ${file.name}. مفتاحان زمنيان مع interpolation خطي. موضع منتصف الحركة X=${mid.x}." }
            catch(t:Throwable){ status.text="تعذر حفظ الحركة: ${t.message}" }
        }.setNegativeButton("إلغاء",null).show()
    }

    private fun openAudioLibrary() {
        val project=currentProject ?: run { status.text="استورد مشروعاً أولاً"; return }
        val files=AudioAssetSystem.list(project)
        val labels=files.map { "${it.name} • ${it.length()/1024} KB" }.toMutableList()
        labels += "+ استيراد ملف صوت"
        android.app.AlertDialog.Builder(this).setTitle("Audio Library").setItems(labels.toTypedArray()) { _,which ->
            if(which==files.size) { val intent=Intent(Intent.ACTION_OPEN_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type="audio/*"; addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) }; startActivityForResult(intent,pickAudio) }
            else playAudio(files[which])
        }.setNegativeButton("إغلاق",null).show()
    }

    private fun playAudio(file:File) {
        try { audioPlayer?.release(); audioPlayer=android.media.MediaPlayer().apply { setDataSource(file.absolutePath); setOnPreparedListener { it.start(); status.text="يعمل الصوت: ${file.name}" }; setOnCompletionListener { status.text="انتهى تشغيل ${file.name}" }; setOnErrorListener { _,what,extra -> status.text="خطأ تشغيل الصوت ($what/$extra)"; true }; prepareAsync() } }
        catch(t:Throwable){ status.text="تعذر تشغيل الصوت: ${t.message}" }
    }

    private fun openUiCanvasEditor() {
        val project=currentProject ?: run { status.text="استورد مشروعاً أولاً"; return }
        val types=UiCanvasSystem.types.toTypedArray()
        android.app.AlertDialog.Builder(this).setTitle("UI Canvas • إضافة عنصر").setItems(types) { _,which ->
            val type=types[which]; val id="${type}_${uiElements.size+1}"
            uiElements += UiElement(id,type,if(type=="Text" || type=="Button") "${type} جديد" else "",80f+uiElements.size*30f,80f+uiElements.size*35f,if(type=="VirtualJoystick")220f else 320f,if(type=="VirtualJoystick")220f else 90f)
            try { val file=File(project,"UI/MainCanvas.hui"); UiCanvasSystem.save(file,uiElements); status.text="تم إنشاء $id وحفظه في UI/MainCanvas.hui. عدد العناصر: ${uiElements.size}. ملف التخطيط يحفظ القياسات ولا يعرض بعد داخل Game View." }
            catch(t:Throwable){ status.text="فشل حفظ واجهة المستخدم: ${t.message}" }
        }.setNegativeButton("إغلاق",null).show()
    }

    private fun openVisualScriptEditor() {
        val project=currentProject ?: run { status.text="استورد مشروعاً أولاً"; return }
        val editor=EditText(this).apply { setText(VisualScriptSystem.examples); minLines=8; gravity=Gravity.TOP or Gravity.START; typeface=android.graphics.Typeface.MONOSPACE; setTextColor(0xFFFFFFFF.toInt()); setPadding(24,18,24,18) }
        val scroll=ScrollView(this).apply { addView(editor) }
        val dialog=android.app.AlertDialog.Builder(this).setTitle("HIND Visual Script • أوامر آمنة").setView(scroll).setPositiveButton("تحقق وتشغيل المعاينة",null).setNeutralButton("حفظ فقط",null).setNegativeButton("إلغاء",null).create()
        dialog.setOnShowListener {
            dialog.getButton(-1).setOnClickListener {
                val scene=currentScene ?: run { status.text="افتح مشهداً أولاً"; return@setOnClickListener }
                val result=VisualScriptSystem.run(editor.text.toString(),scene)
                if(result.errors.isNotEmpty()) { status.text=result.errors.joinToString("\n"); return@setOnClickListener }
                currentScene=result.scene; renderer.scene=result.scene; refreshHierarchy(); selectedObject?.let { old -> selectedObject=result.scene.objects.firstOrNull{it.name==old.name}; selectedObject?.let(::renderInspector) }
                status.text="تم تنفيذ المعاينة الآمنة.\n${result.logs.joinToString("\n")}\nاحفظ المشهد لتثبيت التغييرات."; dialog.dismiss()
            }
            dialog.getButton(-3).setOnClickListener {
                val file=File(project,"Scripts/Main.hscript"); file.parentFile?.mkdirs(); file.writeText(editor.text.toString())
                val errors=VisualScriptSystem.validate(editor.text.toString()); status.text=if(errors.isEmpty()) "تم حفظ السكربت النصي الآمن في ${file.relativeTo(project).path}" else errors.joinToString("\n"); dialog.dismiss()
            }
        }
        dialog.show()
    }

    private fun showFilesOnly(){ hierarchy.removeAllViews(); currentProject?.walkTopDown()?.filter{it.isFile}?.take(250)?.forEach{ addHierarchyRow(it.relativeTo(currentProject!!).path) } }
    private fun openScenePicker(){
        val dir=currentProject ?: run { status.text="استورد مشروعاً أولاً"; return }
        val scenes=File(dir,"scenes").listFiles()?.filter{it.isFile && it.extension.equals("hscene",true)}.orEmpty()
        if(scenes.isEmpty()){status.text="لا توجد مشاهد .hscene";return}
        android.app.AlertDialog.Builder(this).setTitle("اختيار مشهد").setItems(scenes.map{it.name}.toTypedArray()){_,which->loadScene(scenes[which])}.setNegativeButton("إلغاء",null).show()
    }
    private fun loadScene(file:File){
        try { renderer.playMode=false; history.clear(); renderer.resetCamera(); val parsed=SceneLoader.load(file); currentScene=parsed; currentSceneFile=file; selectedObject=null; renderer.selectedObjectName=null; renderer.scene=parsed; currentProject = currentProject ?: file.parentFile?.parentFile; currentProject?.let { loadSceneAssets(parsed, it) }; hierarchy.removeAllViews()
            parsed.objects.forEach { o -> addHierarchyRow("▣  ${o.name}   [${o.components.joinToString()}]") }
            status.text="المشهد: ${parsed.name} • ${parsed.objects.size} عنصر"
            if(parsed.warnings.isNotEmpty()) status.text="${status.text}\n${parsed.warnings.take(3).joinToString("\n")}"
        } catch(t:Throwable){ status.text="تعذر فتح المشهد: ${t.message}" }
    }
    private fun showAssets(){
        val project=currentProject ?: run { status.text="استورد مشروعاً أولاً"; return }
        val assets=AssetDatabase.list(project)
        if(assets.length()==0){ status.text="مكتبة الأصول فارغة. استورد ملف GLB."; return }
        val rows=(0 until assets.length()).mapNotNull { assets.optJSONObject(it) }.map { a ->
            "${a.optString("path")}\n${a.optLong("bytes")} bytes • ${a.optInt("meshes")} meshes • ${a.optLong("vertices")} vertices"
        }
        val entries=(0 until assets.length()).mapNotNull { assets.optJSONObject(it) }
        android.app.AlertDialog.Builder(this).setTitle("Asset Database • ${rows.size} أصل").setItems(rows.toTypedArray()){ _, which ->
            try {
                val relative=entries[which].optString("path")
                val file=File(project,relative)
                require(SceneAssetReference.resolve(project, relative).isFile) { "مسار الأصل غير صالح" }
                val mesh=GlbMeshLoader.load(file)
                attachImportedModel(file, mesh, assignToSelected = selectedObject != null)
                status.text="تم ربط الأصل ${file.name} بعنصر المشهد."
            } catch(t:Throwable) { status.text="تعذرت معاينة الأصل: ${t.message}" }
        }.setPositiveButton("حسناً",null).show()
    }
    private fun addHierarchyRow(value:String){
        val tv=TextView(this).apply { text=value; textSize=12f; setTextColor(0xFFD8DDE6.toInt()); setPadding(8,7,8,7) }
        val objectName = value.substringAfter("▣  ").substringBefore("   [").trim()
        val obj = currentScene?.objects?.firstOrNull { it.name == objectName }
        if (obj != null) tv.setOnClickListener { selectObject(obj) }
        hierarchy.addView(tv)
    }
    private fun selectObject(obj: SceneObject) {
        selectedObject = obj
        renderer.selectedObjectName = obj.name
        renderInspector(obj)
        status.text = "تم تحديد: ${obj.name}"
    }

    private fun renderInspector(obj: SceneObject) {
        inspector.text = "Name: ${obj.name}\nAsset: ${obj.assetPath ?: "Primitive / None"}\n\nTransform\nPosition: X ${obj.x}  Y ${obj.y}  Z ${obj.z}\nRotation: X ${obj.rx}  Y ${obj.ry}  Z ${obj.rz}\nScale: X ${obj.sx}  Y ${obj.sy}  Z ${obj.sz}\n\nMaterial\nColor: ${obj.colorHex} • Metallic: ${obj.metallic} • Roughness: ${obj.roughness}\nPhysics: Mass ${obj.mass} • Gravity ${obj.gravity}\nLight intensity: ${obj.lightIntensity}\n\nComponents\n${if (obj.components.isEmpty()) "لا توجد مكونات مسجلة" else obj.components.joinToString("\n") }"
    }

    private fun editSelectedTransform() {
        val selected = selectedObject ?: run { status.text="حدد عنصراً أولاً من Hierarchy"; return }
        val fields = listOf("Position X" to selected.x, "Position Y" to selected.y, "Position Z" to selected.z,
            "Rotation X (degrees)" to selected.rx, "Rotation Y (degrees)" to selected.ry, "Rotation Z (degrees)" to selected.rz,
            "Scale X" to selected.sx, "Scale Y" to selected.sy, "Scale Z" to selected.sz)
        val inputs = fields.map { (label, value) ->
            val row = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(0,4,0,4) }
            row.addView(TextView(this).apply { text=label; setTextColor(0xFFD8DDE6.toInt()) })
            val edit = EditText(this).apply { setText(value.toString()); inputType=InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_SIGNED or InputType.TYPE_NUMBER_FLAG_DECIMAL; setTextColor(0xFFFFFFFF.toInt()); setSingleLine(true) }
            row.addView(edit)
            row to edit
        }
        val content = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(36,8,36,0) }
        inputs.forEach { content.addView(it.first) }
        android.app.AlertDialog.Builder(this).setTitle("تعديل ${selected.name}").setView(ScrollView(this).apply { addView(content) })
            .setPositiveButton("تطبيق", null).setNegativeButton("إلغاء", null).create().also { dialog ->
                dialog.setOnShowListener {
                    dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                        val values = inputs.map { it.second.text.toString().trim().toFloatOrNull() }
                        if (values.any { it == null || !it.isFinite() }) { status.text="أدخل أرقاماً صحيحة لكل الحقول"; return@setOnClickListener }
                        val v=values.map { it!! }
                        history.push(currentScene)
                        val updated=selected.copy(x=v[0],y=v[1],z=v[2],rx=v[3]%360f,ry=v[4]%360f,rz=v[5]%360f,sx=v[6].coerceIn(0.01f,100f),sy=v[7].coerceIn(0.01f,100f),sz=v[8].coerceIn(0.01f,100f))
                        val scene=currentScene ?: return@setOnClickListener
                        currentScene=scene.copy(objects=scene.objects.map { if(it.name==selected.name) updated else it })
                        selectedObject=updated; renderer.scene=currentScene; renderer.selectedObjectName=updated.name
                        renderInspector(updated); dialog.dismiss(); status.text="تم تعديل ${updated.name}. اضغط حفظ المشهد لتثبيت التغييرات."
                    }
                }
                dialog.show()
            }
    }

    private fun refreshHierarchy() {
        hierarchy.removeAllViews()
        currentScene?.objects?.forEach { addHierarchyRow("▣  ${it.name}   [${it.components.joinToString()}]") }
    }

    private fun addSceneCube() {
        val scene = currentScene ?: run { status.text="افتح مشهداً أولاً"; return }
        val baseName = "Cube"
        var n = 1
        while (scene.objects.any { it.name == "${baseName}_$n" }) n++
        history.push(scene)
        val obj = SceneObject("${baseName}_$n", 0f, 1f, 0f, 1f, 1f, 1f, listOf("MeshRenderer"))
        currentScene = scene.copy(objects = scene.objects + obj)
        renderer.scene = currentScene
        refreshHierarchy(); selectObject(obj)
        status.text="تمت إضافة ${obj.name}. احفظ المشهد لتثبيت العنصر."
    }

    private fun duplicateSelected() {
        val selected = selectedObject ?: run { status.text="حدد عنصراً أولاً"; return }
        val scene = currentScene ?: return
        var n = 1
        while (scene.objects.any { it.name == "${selected.name}_Copy$n" }) n++
        history.push(scene)
        val copy = selected.copy(name="${selected.name}_Copy$n", x=selected.x+1f, z=selected.z+1f)
        currentScene = scene.copy(objects=scene.objects + copy)
        renderer.scene=currentScene; refreshHierarchy(); selectObject(copy)
        status.text="تم نسخ العنصر. احفظ المشهد لتثبيت التغيير."
    }

    private fun deleteSelected() {
        val selected = selectedObject ?: run { status.text="حدد عنصراً أولاً"; return }
        android.app.AlertDialog.Builder(this).setTitle("حذف ${selected.name}؟")
            .setMessage("سيتم حذف العنصر من المشهد الحالي. احفظ المشهد لتثبيت الحذف.")
            .setPositiveButton("حذف") { _, _ ->
                history.push(currentScene)
                currentScene = currentScene?.copy(objects=currentScene!!.objects.filterNot { it.name == selected.name })
                selectedObject=null; renderer.selectedObjectName=null; renderer.scene=currentScene
                inspector.text="حدد عنصراً من Hierarchy لعرض خصائصه"; refreshHierarchy()
                status.text="تم حذف العنصر من الذاكرة. احفظ المشهد لتثبيت الحذف."
            }.setNegativeButton("إلغاء",null).show()
    }

    private fun applyGizmoDrag(dx: Float, dy: Float) {
        val selected = selectedObject ?: return
        val scene = currentScene ?: return
        val updated = when(gizmoMode) {
            "move" -> selected.copy(x=selected.x + dx*0.025f, z=selected.z + dy*0.025f)
            "rotate" -> selected.copy(ry=(selected.ry + dx*0.6f)%360f, rx=(selected.rx + dy*0.6f)%360f)
            "scale" -> selected.copy(sx=(selected.sx + dx*0.01f).coerceIn(0.05f,50f), sz=(selected.sz + dy*0.01f).coerceIn(0.05f,50f))
            else -> selected
        }
        currentScene=scene.copy(objects=scene.objects.map { if(it.name==selected.name) updated else it })
        selectedObject=updated; renderer.scene=currentScene; renderInspector(updated)
    }

    private fun manageComponents() {
        val selected=selectedObject ?: run { status.text="حدد عنصراً أولاً"; return }
        val available=ComponentRegistry.all.filter { it.id !in selected.components }
        val labels=available.map { "${it.title}\n${it.description}" }.toTypedArray()
        if(labels.isEmpty()){ status.text="كل المكونات المتاحة مضافة لهذا العنصر"; return }
        android.app.AlertDialog.Builder(this).setTitle("إضافة Component إلى ${selected.name}")
            .setItems(labels) { _, which ->
                val definition=available[which]; val scene=currentScene ?: return@setItems
                history.push(scene)
                val updated=selected.copy(components=(selected.components + definition.id).distinct())
                currentScene=scene.copy(objects=scene.objects.map { if(it.name==selected.name) updated else it })
                selectedObject=updated; renderer.scene=currentScene; renderInspector(updated); refreshHierarchy()
                status.text="تمت إضافة ${definition.title}. احفظ المشهد لتثبيت التغيير."
            }.setNegativeButton("إلغاء",null).show()
    }

    private fun addTerrain() {
        val scene=currentScene ?: run { status.text="افتح مشهداً أولاً"; return }
        if(scene.objects.any { it.components.contains("Terrain") }) { status.text="يوجد Terrain بالفعل في المشهد"; return }
        history.push(scene)
        val terrain=SceneObject("Terrain_1",0f,-0.25f,0f,1.5f,1f,1.5f,listOf("Transform","Terrain"))
        currentScene=scene.copy(objects=scene.objects+terrain); renderer.scene=currentScene; refreshHierarchy(); selectObject(terrain)
        status.text="تم إنشاء تضاريس إجرائية. احفظ المشهد لتثبيتها."
    }


    private fun runtimeSlot(): File = File(File(filesDir, "runtime_saves"), "slot01.hsave")

    private fun openRuntimeTools() {
        val choices = arrayOf("حفظ تقدم اللعبة (Slot 1)", "تحميل تقدم اللعبة (Slot 1)", "تبديل منظور الكاميرا FPS / TPS", "فحص التصادمات")
        android.app.AlertDialog.Builder(this).setTitle("HIND Runtime Systems").setItems(choices) { _, which ->
            when(which) {
                0 -> {
                    val scene=currentScene
                    if(scene==null) status.text="افتح مشهداً أولاً" else try {
                        RuntimeSaveStore.save(runtimeSlot(),scene,runtimePlayerState)
                        status.text="تم حفظ تقدم اللعبة محلياً في Slot 1"
                    } catch(e:Exception) { status.text="فشل الحفظ: ${e.message}" }
                }
                1 -> try {
                    val loaded=RuntimeSaveStore.load(runtimeSlot())
                    runtimePlayerState=loaded.player
                    val old=currentScene
                    if(old!=null) {
                        val restored=old.copy(objects=loaded.objects)
                        currentScene=restored; renderer.scene=restored; refreshHierarchy()
                        selectedObject=restored.objects.firstOrNull(); selectedObject?.let(::renderInspector)
                    }
                    status.text="تم تحميل Slot 1 للمستوى ${loaded.levelId}. موقع اللاعب: ${loaded.player.x}, ${loaded.player.y}, ${loaded.player.z}"
                } catch(e:Exception) { status.text="تعذر تحميل الحفظ: ${e.message}" }
                2 -> {
                    followCamera.mode=if(followCamera.mode==CameraMode.THIRD_PERSON) CameraMode.FIRST_PERSON else CameraMode.THIRD_PERSON
                    val pose=followCamera.pose(runtimePlayerState)
                    status.text="وضع ${followCamera.mode}: Camera (${"%.2f".format(pose.x)}, ${"%.2f".format(pose.y)}, ${"%.2f".format(pose.z)})"
                }
                3 -> scanCollisions()
            }
        }.setNegativeButton("إغلاق",null).show()
    }

    private fun runCharacterTest() {
        var state=runtimePlayerState
        repeat(60) { state=characterMotor.step(state,CharacterInput(forward=1f,jumpPressed=it==0),1f/60f,cameraYawDegrees=0f,sprint=true) }
        runtimePlayerState=state
        val pose=followCamera.pose(state)
        status.text="اختبار Character Motor: X=${"%.2f".format(state.x)} Y=${"%.2f".format(state.y)} Z=${"%.2f".format(state.z)} | Camera ${followCamera.mode} (${"%.1f".format(pose.x)}, ${"%.1f".format(pose.y)}, ${"%.1f".format(pose.z)})"
    }

    private fun scanCollisions() {
        val scene=currentScene ?: run { status.text="افتح مشهداً أولاً"; return }
        val hits=collisionWorld.detect(scene.objects)
        status.text=if(hits.isEmpty()) "فحص AABB: لم يتم العثور على تداخل بين العناصر ذات Collider/RigidBody" else "تداخلات AABB (${hits.size}): " + hits.take(8).joinToString { "${it.first} ↔ ${it.second}" }
    }

    private fun togglePlay() {
        if(currentScene==null){ status.text="افتح مشهداً قبل التشغيل"; return }
        if (!renderer.playMode) renderer.beginRuntime() else renderer.endRuntime()
        status.text=if(renderer.playMode) "PLAY MODE: فيزياء معاينة للجاذبية والتلامس مع الأرض. اضغط للإيقاف." else "تم إيقاف التشغيل واسترجاع حالة المشهد قبل Play."
    }

    private fun focusSelected() {
        val obj=selectedObject ?: run { status.text="حدد عنصراً أولاً"; return }
        renderer.focusOn(obj.x,obj.y,obj.z); status.text="تم تركيز الكاميرا على ${obj.name}"
    }

    private fun editSelectedMaterial() {
        val selected=selectedObject ?: run { status.text="حدد عنصراً أولاً"; return }
        val fields=listOf("لون المادة #RRGGBB" to selected.colorHex, "Metallic (0 إلى 1)" to selected.metallic.toString(), "Roughness (0.04 إلى 1)" to selected.roughness.toString())
        val edits=fields.map { (label,value) ->
            val box=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(0,5,0,5) }
            box.addView(TextView(this).apply { text=label; setTextColor(0xFFD8DDE6.toInt()) })
            val input=EditText(this).apply { setText(value); setTextColor(0xFFFFFFFF.toInt()); setSingleLine(true) }
            box.addView(input); input
        }
        val panel=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(32,8,32,0); edits.forEach { addView(it) } }
        val dialog=android.app.AlertDialog.Builder(this).setTitle("Material • ${selected.name}").setView(ScrollView(this).apply { addView(panel) }).setPositiveButton("تطبيق",null).setNegativeButton("إلغاء",null).create()
        dialog.setOnShowListener { dialog.getButton(-1).setOnClickListener {
            val color=edits[0].text.toString().trim(); val metallic=edits[1].text.toString().toFloatOrNull(); val roughness=edits[2].text.toString().toFloatOrNull()
            val error=if(metallic==null || roughness==null) "قيم Metallic وRoughness يجب أن تكون أرقاماً" else MaterialValidator.validate(color,metallic,roughness)
            if(error!=null){ status.text=error; return@setOnClickListener }
            val scene=currentScene ?: return@setOnClickListener; history.push(scene)
            val updated=selected.copy(colorHex=color.uppercase(),metallic=metallic!!,roughness=roughness!!)
            currentScene=scene.copy(objects=scene.objects.map { if(it.name==selected.name) updated else it }); selectedObject=updated; renderer.scene=currentScene
            renderInspector(updated); status.text="تم تحديث مادة ${updated.name}. احفظ المشهد."; dialog.dismiss()
        } }; dialog.show() }

    private fun editSelectedLight() {
        val selected=selectedObject ?: run { status.text="حدد عنصراً أولاً"; return }
        if(!selected.components.contains("DirectionalLight")){ status.text="أضف Directional Light من Components أولاً"; return }
        val input=EditText(this).apply { setText(selected.lightIntensity.toString()); inputType=InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL; setTextColor(0xFFFFFFFF.toInt()) }
        android.app.AlertDialog.Builder(this).setTitle("شدة الإضاءة 0 إلى 2").setView(input).setPositiveButton("حفظ") { _,_ ->
            val value=input.text.toString().toFloatOrNull()
            if(value==null || !value.isFinite()){ status.text="قيمة غير صحيحة"; return@setPositiveButton }
            val scene=currentScene ?: return@setPositiveButton; history.push(scene); val updated=selected.copy(lightIntensity=value.coerceIn(0f,2f))
            currentScene=scene.copy(objects=scene.objects.map { if(it.name==selected.name) updated else it }); selectedObject=updated; renderer.scene=currentScene; renderInspector(updated); status.text="تم تحديث شدة الضوء. احفظ المشهد."
        }.setNegativeButton("إلغاء",null).show()
    }

    private fun editSelectedPhysics() {
        val selected=selectedObject ?: run { status.text="حدد عنصراً أولاً"; return }
        if(!selected.components.contains("RigidBody")){ status.text="أضف Rigid Body من Components أولاً"; return }
        val input=EditText(this).apply { setText(selected.mass.toString()); inputType=InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL; setTextColor(0xFFFFFFFF.toInt()) }
        val gravityCheck=CheckBox(this).apply { text="تفعيل الجاذبية"; isChecked=selected.gravity; setTextColor(0xFFD8DDE6.toInt()) }
        val panel=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(32,8,32,0); addView(input); addView(gravityCheck) }
        android.app.AlertDialog.Builder(this).setTitle("كتلة الجسم Mass").setView(panel).setPositiveButton("حفظ الكتلة والجاذبية") { _,_ ->
            val mass=input.text.toString().toFloatOrNull()
            if(mass==null || !mass.isFinite() || mass<=0f){ status.text="أدخل كتلة أكبر من صفر"; return@setPositiveButton }
            val scene=currentScene ?: return@setPositiveButton; history.push(scene); val updated=selected.copy(mass=mass.coerceIn(0.01f,10000f),gravity=gravityCheck.isChecked)
            currentScene=scene.copy(objects=scene.objects.map { if(it.name==selected.name) updated else it }); selectedObject=updated; renderer.scene=currentScene; renderInspector(updated); status.text="تم تحديث الكتلة وتبديل الجاذبية إلى ${updated.gravity}. احفظ المشهد."
        }.setNegativeButton("إلغاء",null).show()
    }

    private fun runProjectAudit() {
        val project = currentProject ?: run { status.text = "استورد مشروعاً أولاً"; return }
        val projectReport = ProjectAudit.scan(project)
        val moduleReport = HindEngineModules.create().resolve()
        val snapshots = currentScene?.objects.orEmpty().map { obj ->
            SceneObjectSnapshot(
                name = obj.name,
                position = listOf(obj.x, obj.y, obj.z),
                rotation = listOf(obj.rx, obj.ry, obj.rz),
                scale = listOf(obj.sx, obj.sy, obj.sz),
                components = obj.components,
                roughness = obj.roughness,
                metallic = obj.metallic
            )
        }
        val sceneIssues = SceneIntegrityAudit.inspect(snapshots)
        val bytesMb = projectReport.totalBytes / (1024.0 * 1024.0)
        val lines = mutableListOf<String>()
        lines += "Project: ${project.name}"
        lines += "Files: ${projectReport.fileCount} • Size: ${"%.2f".format(bytesMb)} MB"
        lines += "Scenes: ${projectReport.scenes} • Models: ${projectReport.models} • Textures: ${projectReport.textures} • Audio: ${projectReport.audio}"
        lines += "Engine module descriptors: ${HindEngineModules.create().size()}"
        lines += "Module dependency resolution: ${if (moduleReport.isValid) "OK" else "FAILED"}"
        if (projectReport.warnings.isNotEmpty()) lines += projectReport.warnings.map { "تحذير المشروع: $it" }
        if (projectReport.errors.isNotEmpty()) lines += projectReport.errors.map { "خطأ المشروع: $it" }
        if (moduleReport.errors.isNotEmpty()) lines += moduleReport.errors
        if (sceneIssues.isNotEmpty()) lines += sceneIssues.map { "${it.severity} ${it.objectName ?: "Scene"}: ${it.message}" }
        if (sceneIssues.isEmpty() && currentScene != null) lines += "Scene integrity: OK"
        if (currentScene == null) lines += "لم يتم فتح مشهد لفحصه"
        val reportText = lines.joinToString("\n")
        status.text = if (projectReport.isHealthy && moduleReport.isValid && sceneIssues.none { it.severity == Severity.ERROR }) "فحص المشروع اكتمل: لا توجد أخطاء حرجة" else "اكتمل الفحص مع ملاحظات تحتاج مراجعة"
        android.app.AlertDialog.Builder(this)
            .setTitle("HIND ENGINE • Project Audit")
            .setMessage(reportText)
            .setPositiveButton("حسناً", null)
            .setNeutralButton("نسخ التقرير") { _, _ ->
                val clipboard = getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                clipboard.setPrimaryClip(android.content.ClipData.newPlainText("HIND Engine Audit", reportText))
                status.text = "تم نسخ تقرير الفحص"
            }.show()
    }

    private fun validateScene() {
        val scene=currentScene ?: run { status.text="افتح مشهداً أولاً"; return }
        val issues=SceneValidator.validate(scene)
        android.app.AlertDialog.Builder(this).setTitle("Scene Validation • ${issues.size} نتيجة")
            .setMessage(issues.joinToString("\n\n")).setPositiveButton("حسناً",null).show()
    }

    private fun undoScene() {
        val restored=history.undo(currentScene) ?: run { status.text="لا توجد خطوة للتراجع"; return }
        currentScene=restored; renderer.scene=restored; selectedObject=restored.objects.firstOrNull { it.name==selectedObject?.name }
        selectedObject?.let { renderer.selectedObjectName=it.name; renderInspector(it) } ?: run { renderer.selectedObjectName=null; inspector.text="حدد عنصراً" }
        refreshHierarchy(); status.text="تم التراجع عن آخر تعديل. احفظ المشهد لتثبيته."
    }

    private fun redoScene() {
        val restored=history.redo(currentScene) ?: run { status.text="لا توجد خطوة لإعادتها"; return }
        currentScene=restored; renderer.scene=restored; selectedObject=restored.objects.firstOrNull { it.name==selectedObject?.name }
        selectedObject?.let { renderer.selectedObjectName=it.name; renderInspector(it) } ?: run { renderer.selectedObjectName=null; inspector.text="حدد عنصراً" }
        refreshHierarchy(); status.text="تمت إعادة التعديل. احفظ المشهد لتثبيته."
    }

    private fun saveCurrentScene() {
        val file=currentSceneFile ?: run { status.text="افتح مشهداً أولاً"; return }
        val scene=currentScene ?: return
        try { SceneLoader.saveTransforms(file,scene); status.text="تم حفظ Transform داخل ${file.name}" }
        catch(t:Throwable) { status.text="فشل حفظ المشهد: ${t.message}" }
    }
    override fun onDestroy() { audioPlayer?.release(); audioPlayer=null; super.onDestroy() }

}