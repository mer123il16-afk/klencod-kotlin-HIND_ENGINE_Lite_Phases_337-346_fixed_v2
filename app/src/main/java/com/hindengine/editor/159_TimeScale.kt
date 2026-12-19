package com.hindengine.editor

class TimeScale(var value:Float=1f) { init { set(value) }; fun set(next:Float){require(next.isFinite()&&next in 0f..4f);value=next}; fun scaledDelta(realDelta:Float):Float { require(realDelta.isFinite()&&realDelta>=0);return realDelta*value } }
