package com.hindengine.editor
fun main() {
 var n=0
 val h=HSceneCommandHistory(0,maxEntries=3,maxBytes=100,estimateBytes={4L})
 check(h.commit("one",1)); n++; check(h.commit("two",2)); n++
 check(h.state()==2 && h.status().undoCount==2); n++
 check(h.undo()==1 && h.state()==1); n++
 check(h.redo()==2 && h.state()==2); n++
 check(!h.commit("noop",2)); n++
 h.markSaved(); check(!h.isDirty()); n++
 h.commit("change",3); check(h.isDirty()); n++
 h.undo(); check(!h.isDirty()); n++
 h.commitTransaction("batch",listOf({it+10},{it*2})); check(h.state()==24); n++
 check(h.undo()==2); n++
 h.redo(); check(h.state()==24); n++
 h.commit("four",27); h.commit("five",28); h.commit("six",29); check(h.status().undoCount==3); n++
 h.reset(7); check(h.state()==7 && !h.status().canUndo && !h.isDirty()); n++
 val tiny=HSceneCommandHistory("a",maxBytes=2,estimateBytes={2L}); tiny.commit("big","b"); check(tiny.state()=="b" && !tiny.status().canUndo); n++
 check(runCatching{HSceneCommandHistory(0,maxEntries=0)}.isFailure); n++
 check(runCatching{h.commit(" ",8)}.isFailure); n++
 println("PASS: phases 337-346, $n assertions")
}
