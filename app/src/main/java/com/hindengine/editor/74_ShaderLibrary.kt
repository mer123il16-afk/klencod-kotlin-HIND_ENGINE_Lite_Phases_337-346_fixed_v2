package com.hindengine.editor

/** Named shader programs and their source revisions. Compilation is delegated to the GLES backend. */
data class HShaderSource(val name:String,val vertex:String,val fragment:String,val revision:Long=1){init{require(name.isNotBlank());require(vertex.isNotBlank()&&fragment.isNotBlank())}}
class HShaderLibrary {
 private val shaders=linkedMapOf<String,HShaderSource>()
 fun register(shader:HShaderSource){require(shader.vertex.contains("void main")&&shader.fragment.contains("void main")){"Shader source must contain main()"};shaders[shader.name]=shader}
 fun get(name:String)=shaders[name]
 fun remove(name:String)=shaders.remove(name)!=null
 fun names()=shaders.keys.toList()
 fun replace(name:String,vertex:String,fragment:String):HShaderSource {val old=shaders[name]?:error("Unknown shader: $name");return HShaderSource(name,vertex,fragment,old.revision+1).also(::register)}
}
