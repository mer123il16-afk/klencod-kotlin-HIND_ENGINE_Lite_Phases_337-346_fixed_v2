package com.hindengine.editor

/** Platform-neutral action mapping. Android touch/gamepad adapters can feed the same actions. */
enum class InputKind { BUTTON, AXIS }
data class InputBinding(val action:String,val control:String,val kind:InputKind=InputKind.BUTTON,val scale:Float=1f)
class InputActionMap {
    private val bindings=mutableListOf<InputBinding>()
    private val buttons=mutableSetOf<String>()
    private val axes=mutableMapOf<String,Float>()
    fun bind(binding:InputBinding) { require(binding.action.isNotBlank() && binding.control.isNotBlank()); bindings.removeAll{it.action==binding.action && it.control==binding.control}; bindings+=binding }
    fun setButton(control:String,down:Boolean) { if(down) buttons+=control else buttons-=control }
    fun setAxis(control:String,value:Float) { axes[control]=value.coerceIn(-1f,1f) }
    fun pressed(action:String):Boolean=bindings.any{it.action==action && it.kind==InputKind.BUTTON && it.control in buttons}
    fun value(action:String):Float=bindings.filter{it.action==action}.sumOf{ b -> (if(b.kind==InputKind.AXIS) axes[b.control]?:0f else if(b.control in buttons) 1f else 0f).times(b.scale).toDouble() }.toFloat().coerceIn(-1f,1f)
    fun actions():Set<String> = bindings.map{it.action}.toSet()
}
