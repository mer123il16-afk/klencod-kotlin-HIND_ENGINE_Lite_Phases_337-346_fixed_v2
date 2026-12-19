package com.hindengine.editor

/** Describes an engine subsystem and the subsystems that must initialize before it. */
data class EngineModuleDescriptor(
    val id: String,
    val title: String,
    val dependencies: Set<String> = emptySet()
)

data class ModuleResolution(
    val ordered: List<EngineModuleDescriptor>,
    val errors: List<String>
) {
    val isValid: Boolean get() = errors.isEmpty() && ordered.isNotEmpty()
}

/** Deterministic dependency resolver. It does not pretend a registered module is fully implemented. */
class EngineModuleRegistry {
    private val modules = linkedMapOf<String, EngineModuleDescriptor>()

    @Synchronized
    fun register(module: EngineModuleDescriptor) {
        require(module.id.matches(Regex("[a-z][a-z0-9_.-]{1,63}"))) { "Invalid module id: ${module.id}" }
        require(module.id !in modules) { "Duplicate module: ${module.id}" }
        modules[module.id] = module
    }

    @Synchronized
    fun resolve(): ModuleResolution {
        val errors = mutableListOf<String>()
        modules.values.forEach { module ->
            (module.dependencies - modules.keys).forEach { missing ->
                errors += "${module.id}: missing dependency '$missing'"
            }
        }
        if (errors.isNotEmpty()) return ModuleResolution(emptyList(), errors)

        val state = mutableMapOf<String, Int>() // 1=visiting, 2=visited
        val result = mutableListOf<EngineModuleDescriptor>()
        val stack = mutableListOf<String>()
        fun visit(id: String) {
            when (state[id]) {
                2 -> return
                1 -> {
                    val start = stack.indexOf(id).coerceAtLeast(0)
                    errors += "Dependency cycle: ${(stack.drop(start) + id).joinToString(" -> ")}"
                    return
                }
            }
            state[id] = 1
            stack += id
            modules.getValue(id).dependencies.sorted().forEach(::visit)
            stack.removeAt(stack.lastIndex)
            state[id] = 2
            result += modules.getValue(id)
        }
        modules.keys.sorted().forEach(::visit)
        return ModuleResolution(if (errors.isEmpty()) result.distinctBy { it.id } else emptyList(), errors.distinct())
    }

    @Synchronized fun size(): Int = modules.size
}

object HindEngineModules {
    fun create(): EngineModuleRegistry = EngineModuleRegistry().apply {
        register(EngineModuleDescriptor("core.math", "3D Math"))
        register(EngineModuleDescriptor("core.scene", "Scene Graph", setOf("core.math")))
        register(EngineModuleDescriptor("core.assets", "Asset Database", setOf("core.scene")))
        register(EngineModuleDescriptor("render.mesh", "Mesh Pipeline", setOf("core.math", "core.assets")))
        register(EngineModuleDescriptor("render.material", "Material System", setOf("render.mesh")))
        register(EngineModuleDescriptor("render.viewport", "Viewport Renderer", setOf("render.material", "core.scene")))
        register(EngineModuleDescriptor("runtime.input", "Input Runtime", setOf("core.scene")))
        register(EngineModuleDescriptor("runtime.physics", "Physics Runtime", setOf("core.math", "core.scene")))
        register(EngineModuleDescriptor("runtime.animation", "Animation Runtime", setOf("core.scene")))
        register(EngineModuleDescriptor("runtime.audio", "Audio Runtime", setOf("core.assets")))
        register(EngineModuleDescriptor("editor.inspector", "Inspector", setOf("core.scene")))
        register(EngineModuleDescriptor("editor.project", "Project Tools", setOf("core.assets")))
        register(EngineModuleDescriptor("build.android", "Android Build Pipeline", setOf("core.assets", "core.scene")))
    }
}
