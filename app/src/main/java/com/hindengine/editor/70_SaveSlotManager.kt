package com.hindengine.editor

import java.io.File
class HSaveSlotManager(private val directory:File,private val maxSlots:Int=8){init{require(maxSlots in 1..100)};private fun file(slot:Int):File{require(slot in 0 until maxSlots);return File(directory,"slot_$slot.json")};fun save(slot:Int,json:String){require(json.isNotBlank());directory.mkdirs();val target=file(slot);val tmp=File(directory,target.name+".tmp");tmp.writeText(json);if(!tmp.renameTo(target)){target.writeText(tmp.readText());tmp.delete()}};fun load(slot:Int)=file(slot).takeIf{it.isFile}?.readText();fun delete(slot:Int)=file(slot).delete();fun slots()=(0 until maxSlots).filter{file(it).isFile}}
