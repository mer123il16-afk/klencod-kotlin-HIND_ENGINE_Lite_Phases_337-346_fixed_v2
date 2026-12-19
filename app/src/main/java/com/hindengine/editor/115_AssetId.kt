package com.hindengine.editor

@JvmInline value class AssetId(val value: String) {
    init { require(value.matches(Regex("[a-zA-Z0-9][a-zA-Z0-9._-]{2,95}"))) }
    companion object { fun fromPath(path: String): AssetId { val clean = requireNotNull(AssetPathPolicy.normalize(path)); return AssetId(clean.lowercase().replace(Regex("[^a-z0-9._-]"), "_")) } }
}
