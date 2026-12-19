package com.hindengine.editor

data class AssetMetadata(val id: AssetId, val path: String, val type: String, val bytes: Long, val modifiedAt: Long) {
    init { require(AssetPathPolicy.normalize(path) != null); require(type.isNotBlank()); require(bytes >= 0); require(modifiedAt >= 0) }
}
