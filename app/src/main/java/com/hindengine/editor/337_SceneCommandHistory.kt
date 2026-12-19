package com.hindengine.editor

/** Bounded immutable-state undo/redo core for editor transactions. */
data class HSceneHistoryEntry<T>(val label: String, val before: T, val after: T, val estimatedBytes: Long)
data class HSceneHistoryStatus(val undoCount: Int, val redoCount: Int, val estimatedBytes: Long, val isDirty: Boolean, val canUndo: Boolean, val canRedo: Boolean)

class HSceneCommandHistory<T>(initialState: T, private val maxEntries: Int = 100, private val maxBytes: Long = 8L * 1024L * 1024L, private val estimateBytes: (T) -> Long = { 1L }) {
    private val undo = ArrayDeque<HSceneHistoryEntry<T>>()
    private val redo = ArrayDeque<HSceneHistoryEntry<T>>()
    private var current: T = initialState
    private var savedState: T = initialState
    private var usedBytes = 0L
    init { require(maxEntries > 0); require(maxBytes > 0L); require(estimateBytes(initialState) >= 0L) }
    fun state(): T = current
    /** Phase 337: commit immutable state, ignoring no-op edits. */
    fun commit(label: String, nextState: T): Boolean {
        require(label.isNotBlank())
        if (nextState == current) return false
        val cost = safeAdd(estimateBytes(current), estimateBytes(nextState))
        require(cost >= 0L)
        val previous = current
        current = nextState
        redo.clear()
        // Phase 338: oversized snapshots apply but are not retained for undo.
        if (cost > maxBytes) { undo.clear(); usedBytes = 0L; return true }
        undo.add(HSceneHistoryEntry(label, previous, nextState, cost))
        usedBytes = safeAdd(usedBytes, cost)
        // Phase 339: enforce count and memory limits, evicting oldest history first.
        while (undo.size > maxEntries || usedBytes > maxBytes) { usedBytes = (usedBytes - undo.removeFirst().estimatedBytes).coerceAtLeast(0L) }
        return true
    }
    /** Phase 340: restore the exact prior snapshot. */
    fun undo(): T? { val e = undo.removeLastOrNull() ?: return null; redo.add(e); usedBytes = (usedBytes-e.estimatedBytes).coerceAtLeast(0L); current=e.before; return current }
    /** Phase 341: reapply the last undone snapshot. */
    fun redo(): T? { val e=redo.removeLastOrNull() ?: return null; undo.add(e); usedBytes=safeAdd(usedBytes,e.estimatedBytes); current=e.after; while(undo.size>maxEntries || usedBytes>maxBytes) usedBytes=(usedBytes-undo.removeFirst().estimatedBytes).coerceAtLeast(0L); return current }
    /** Phase 342: set the saved checkpoint without discarding history. */
    fun markSaved() { savedState=current }
    /** Phase 343: detect unsaved changes by value. */
    fun isDirty() = current != savedState
    /** Phase 344: clear history and establish a new base state. */
    fun reset(state: T = current, markAsSaved: Boolean = true) { current=state; if(markAsSaved) savedState=state; undo.clear(); redo.clear(); usedBytes=0L }
    /** Phase 345: expose immutable status for editor UI and diagnostics. */
    fun status() = HSceneHistoryStatus(undo.size,redo.size,usedBytes,isDirty(),undo.isNotEmpty(),redo.isNotEmpty())
    /** Phase 346: group multiple edits into one atomic undo step. */
    fun commitTransaction(label: String, edits: List<(T)->T>): Boolean { if(edits.isEmpty()) return false; return commit(label,edits.fold(current){s,edit->edit(s)}) }
    private fun safeAdd(a:Long,b:Long):Long { require(a>=0L && b>=0L); return if(Long.MAX_VALUE-a<b) Long.MAX_VALUE else a+b }
}
