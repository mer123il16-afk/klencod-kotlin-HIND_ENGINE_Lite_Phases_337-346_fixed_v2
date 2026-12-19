package com.hindengine.editor

class InputRepeat(private val delayMs:Long=350,private val intervalMs:Long=80) { init { require(delayMs>=0&&intervalMs>0) }; private var started:Long?=null; private var last:Long=0; fun update(pressed:Boolean,now:Long):Boolean { if(!pressed){started=null;last=0;return false};val s=started;if(s==null){started=now;last=now;return true};if(now-s>=delayMs&&now-last>=intervalMs){last=now;return true};return false } }
