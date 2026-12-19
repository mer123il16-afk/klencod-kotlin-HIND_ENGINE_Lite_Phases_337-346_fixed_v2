package com.hindengine.editor

enum class RenderLayer(val order:Int) { BACKGROUND(0),OPAQUE(100),CUTOUT(200),TRANSPARENT(300),OVERLAY(400),UI(500) }
