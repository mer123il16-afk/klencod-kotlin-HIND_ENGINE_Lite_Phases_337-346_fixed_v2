package com.hindengine.editor

/** Safe, deliberately small event-command language. It never executes Kotlin, Java, shell, or downloaded code. */
data class ScriptResult(val scene:SceneData, val logs:List<String>, val errors:List<String>)
object VisualScriptSystem {
    val examples = "# HIND visual script\non_start\nlog Game started\nmove Cube_1 0 2 0\nset_color Cube_1 #FF8800"
    fun validate(source:String):List<String> {
        val errors=mutableListOf<String>()
        source.lines().forEachIndexed { i,raw ->
            val line=raw.trim(); if(line.isEmpty() || line.startsWith("#")) return@forEachIndexed
            val p=line.split(Regex("\\s+"))
            val ok=when(p[0]) {
                "on_start" -> p.size==1
                "log" -> p.size>=2
                "move" -> p.size==5 && p.drop(2).all { it.toFloatOrNull()?.isFinite()==true }
                "set_color" -> p.size==3 && p[2].matches(Regex("#[0-9A-Fa-f]{6}"))
                else -> false
            }
            if(!ok) errors += "السطر ${i+1}: أمر أو عدد معاملات غير صحيح (${p[0]})"
        }
        return errors
    }
    fun run(source:String, scene:SceneData):ScriptResult {
        val errors=validate(source); if(errors.isNotEmpty()) return ScriptResult(scene, emptyList(), errors)
        var objects=scene.objects.toMutableList(); val logs=mutableListOf<String>()
        source.lines().map{it.trim()}.filter{it.isNotEmpty() && !it.startsWith("#")}.forEach { line ->
            val p=line.split(Regex("\\s+"))
            when(p[0]) {
                "on_start" -> logs += "حدث بدء التشغيل"
                "log" -> logs += p.drop(1).joinToString(" ")
                "move" -> { val i=objects.indexOfFirst{it.name==p[1]}; if(i<0) logs += "لم يتم العثور على العنصر ${p[1]}" else objects[i]=objects[i].copy(x=p[2].toFloat(),y=p[3].toFloat(),z=p[4].toFloat()) }
                "set_color" -> { val i=objects.indexOfFirst{it.name==p[1]}; if(i<0) logs += "لم يتم العثور على العنصر ${p[1]}" else objects[i]=objects[i].copy(colorHex=p[2].uppercase()) }
            }
        }
        return ScriptResult(scene.copy(objects=objects),logs,emptyList())
    }
}
