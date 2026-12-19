package com.hindengine.editor

data class ImportReport(val source: String, val imported: Int, val skipped: Int, val warnings: List<String>, val errors: List<String>) {
    init { require(source.isNotBlank() && imported >= 0 && skipped >= 0) }
    val successful get() = errors.isEmpty() && imported > 0
    val summary get() = "Imported $imported, skipped $skipped, warnings ${warnings.size}, errors ${errors.size}"
}
