package com.hindengine.editor

object ScriptPermissions { val allowed=setOf("scene.read","scene.write","input.read","physics.query","audio.play"); fun validate(requested:Set<String>)=requested.filter{it !in allowed}.sorted(); fun canRun(requested:Set<String>)=validate(requested).isEmpty() }
