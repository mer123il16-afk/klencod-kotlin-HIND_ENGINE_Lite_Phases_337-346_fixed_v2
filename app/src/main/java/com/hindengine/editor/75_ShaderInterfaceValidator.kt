package com.hindengine.editor

/** Conservative source-level checks; this is not a GLSL compiler. */
data class HShaderIssue(val severity:String,val message:String)
object HShaderValidator {
 fun validate(s:HShaderSource):List<HShaderIssue>{val out=mutableListOf<HShaderIssue>(); listOf("vertex" to s.vertex,"fragment" to s.fragment).forEach{(label,src)->
  if(!Regex("\\bvoid\\s+main\\s*\\(").containsMatchIn(src))out+=HShaderIssue("error","$label shader has no main function")
  if(src.count{it=='{'}!=src.count{it=='}'})out+=HShaderIssue("error","$label shader has unbalanced braces")
  if(Regex("\\bgl_FragColor\\b").containsMatchIn(src)&&label=="vertex")out+=HShaderIssue("warning","gl_FragColor used in vertex shader")
  if(src.contains("#version 300")&&src.contains("attribute "))out+=HShaderIssue("warning","GLSL 300 uses in/out instead of attribute")
 };return out}
}
