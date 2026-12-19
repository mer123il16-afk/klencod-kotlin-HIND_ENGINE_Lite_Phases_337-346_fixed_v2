package com.hindengine.editor

/** Small thread-safe reference-counted cache with a byte budget and least-recently-used eviction. */
class ResourceCache<K : Any, V : Any>(
    private val byteBudget: Long,
    private val sizeOf: (V) -> Long,
    private val onEvict: (V) -> Unit = {}
) {
    private data class Entry<V>(val value: V, val bytes: Long, var references: Int, var touched: Long)
    private val entries = linkedMapOf<K, Entry<V>>()
    private var clock = 0L
    var usedBytes: Long = 0
        private set

    init { require(byteBudget > 0) }

    @Synchronized
    fun put(key: K, value: V): Boolean {
        val bytes = sizeOf(value)
        require(bytes >= 0) { "Resource size cannot be negative" }
        if (bytes > byteBudget) return false
        val existing = entries[key]
        if (existing != null && existing.references > 0) return false
        val old = entries.remove(key)
        if (old != null) {
            usedBytes -= old.bytes
            onEvict(old.value)
        }
        evictUntilFits(bytes)
        if (usedBytes + bytes > byteBudget) return false
        entries[key] = Entry(value, bytes, 1, ++clock)
        usedBytes += bytes
        return true
    }

    @Synchronized
    fun acquire(key: K): V? {
        val entry = entries[key] ?: return null
        entry.references++
        entry.touched = ++clock
        return entry.value
    }

    @Synchronized
    fun release(key: K): Boolean {
        val entry = entries[key] ?: return false
        if (entry.references > 0) entry.references--
        entry.touched = ++clock
        return true
    }

    @Synchronized
    fun get(key: K): V? {
        val entry = entries[key] ?: return null
        entry.touched = ++clock
        return entry.value
    }

    @Synchronized
    fun trimTo(targetBytes: Long) {
        require(targetBytes >= 0)
        while (usedBytes > targetBytes) {
            val candidate = entries.entries.filter { it.value.references == 0 }.minByOrNull { it.value.touched } ?: break
            entries.remove(candidate.key)
            usedBytes -= candidate.value.bytes
            onEvict(candidate.value.value)
        }
    }

    @Synchronized fun count(): Int = entries.size
    @Synchronized fun referenceCount(key: K): Int = entries[key]?.references ?: 0

    private fun evictUntilFits(incoming: Long) {
        while (usedBytes + incoming > byteBudget) {
            val candidate = entries.entries.filter { it.value.references == 0 }.minByOrNull { it.value.touched } ?: break
            entries.remove(candidate.key)
            usedBytes -= candidate.value.bytes
            onEvict(candidate.value.value)
        }
    }
}
