import com.hindengine.editor.*
import java.io.File

fun main() {
    val input=InputActionMap(); input.bind(InputBinding("jump","SPACE")); input.setButton("SPACE",true); check(input.pressed("jump"))
    val target=CombatTarget("enemy",Vec3(0f,0f,-5f),Vec3(1f,1f,1f)); val shot=WeaponCombatSystem.fire(Vec3(0f,0f,0f),Vec3(0f,0f,-1f),20f,25f,listOf(target)); check(shot.targetId=="enemy" && target.health==75f)
    val ai=EnemyAgent("bot",Vec3(0f,0f,0f)); val aiOut=EnemyAiSystem.update(ai,Vec3(0f,0f,-5f),true,0.1f); check(aiOut.agent.state==EnemyState.CHASE)
    val nav=NavigationGrid(5,5,setOf(GridCell(1,0))); val path=nav.findPath(GridCell(0,0),GridCell(2,0)); check(path.first()==GridCell(0,0)&&path.last()==GridCell(2,0))
    check(RaycastSystem.cast(Vec3(0f,0f,0f),Vec3(0f,0f,-1f),20f,listOf(target))?.id=="enemy")
    val inv=InventorySystem(mapOf("ammo" to ItemDefinition("ammo","Ammo",10)),2); check(inv.add("ammo",15)==0&&inv.count("ammo")==15); check(inv.remove("ammo",5)&&inv.count("ammo")==10)
    val quests=QuestTracker(); quests.start(QuestDefinition("q","Quest",listOf(QuestObjective("kill",2)))); check(quests.advance("q","kill",2)&&quests.completed("q"))
    val dialogue=DialogueGraph(listOf(DialogueNode("a","NPC","Hi",listOf(DialogueChoice("Next","b"))),DialogueNode("b","NPC","Bye")),"a"); check(dialogue.choose(0)?.id=="b")
    val particles=ParticleEmitterSystem(rate=20f); check(particles.update(Vec3(0f,0f,0f),0.1f).isNotEmpty())
    val mixer=AudioMixerSystem(); mixer.setVolume("Music",0.5f); check(mixer.effectiveVolume("Music")==0.5f)
    val loc=LocalizationSystem(mapOf("ar" to mapOf("hello" to "مرحبا"),"en" to mapOf("hello" to "Hello"))); check(loc.text("hello")=="مرحبا"&&loc.direction()==TextDirection.RTL); check(loc.setLocale("en")&&loc.direction()==TextDirection.LTR)
    val profiler=RuntimeProfiler(); profiler.begin("tick"); Thread.sleep(2); check(profiler.end("tick")>0.0&&profiler.report().containsKey("tick"))
    val temp=File.createTempFile("hind-assets","dir"); temp.delete(); temp.mkdirs(); File(temp,"model.glb").writeBytes(byteArrayOf(1,2,3)); check(AssetCatalogSystem.scan(temp).single().extension=="glb")
    File(temp,"hind.json").writeText("{}"); check(ProjectValidationSystem.validate(temp).files==2); temp.deleteRecursively()
    check(BuildProfileSystem.validate(AndroidBuildProfile(applicationId="com.hind.game")).valid)
    val packages=listOf(EnginePackage("base","1"),EnginePackage("game","1",mapOf("base" to "1"))); check(PackageDependencySystem.validate(packages).isEmpty()); check(PackageDependencySystem.topological(packages).last().id=="game")
    val session=NetworkSessionModel("room"); check(session.join(NetworkPeer("host","Host",true))); check(session.start("host"))
    println("PASS: 17 system smoke checks")
}
