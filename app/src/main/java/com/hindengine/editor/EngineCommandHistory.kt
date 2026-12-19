package com.hindengine.editor

/** Snapshot history for immutable editor state. Caller supplies snapshot copies. */
class EngineCommandHistory<T>(private val capacity: Int = 100) {
    private val undo = mutableListOf<T>()
    private val redo = mutableListOf<T>()
    init { require(capacity > 0) }

    @Synchronized fun record(snapshot: T) {
        undo.add(snapshot)
        while (undo.size > capacity) undo.removeAt(0)
        redo.clear()
    }

    @Synchronized fun undo(current: T): T? {
        if (undo.isEmpty()) return null
        redo.add(current)
        return undo.removeAt(undo.lastIndex)
    }

    @Synchronized fun redo(current: T): T? {
        if (redo.isEmpty()) return null
        undo.add(current)
        while (undo.size > capacity) undo.removeAt(0)
        return redo.removeAt(redo.lastIndex)
    }

    @Synchronized fun clear() { undo.clear(); redo.clear() }
    @Synchronized fun canUndo(): Boolean = undo.isNotEmpty()
    @Synchronized fun canRedo(): Boolean = redo.isNotEmpty()
}
