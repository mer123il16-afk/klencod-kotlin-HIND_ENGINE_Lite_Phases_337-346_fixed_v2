package com.hindengine.editor

import org.json.JSONObject
import java.io.File
import java.io.RandomAccessFile

/** Strict metadata/structure reader for binary glTF 2.0. It does not claim to render meshes. */
data class GlbInfo(
    val version: Int,
    val fileBytes: Long,
    val meshCount: Int,
    val primitiveCount: Int,
    val vertexCount: Long,
    val indexCount: Long,
    val materialCount: Int,
    val nodeCount: Int,
    val warnings: List<String>
)

object GlbInspector {
    private const val MAGIC = 0x46546C67
    private const val JSON_CHUNK = 0x4E4F534A
    private const val MAX_JSON = 32 * 1024 * 1024

    fun inspect(file: File): GlbInfo {
        require(file.isFile && file.length() >= 20) { "ملف GLB قصير أو غير موجود" }
        RandomAccessFile(file, "r").use { raf ->
            val magic = readU32(raf)
            require(magic == MAGIC) { "توقيع GLB غير صحيح" }
            val version = readU32(raf)
            require(version == 2) { "يدعم HIND حالياً glTF Binary 2.0 فقط" }
            val declaredLength = readU32(raf).toLong()
            require(declaredLength == file.length()) { "حجم GLB المعلن لا يطابق حجم الملف" }
            val chunkLength = readU32(raf).toLong()
            val chunkType = readU32(raf)
            require(chunkType == JSON_CHUNK) { "أول كتلة في GLB يجب أن تكون JSON" }
            require(chunkLength in 2..MAX_JSON.toLong() && chunkLength <= raf.length() - raf.filePointer) { "حجم JSON غير صالح" }
            val bytes = ByteArray(chunkLength.toInt())
            raf.readFully(bytes)
            val json = JSONObject(String(bytes, Charsets.UTF_8).trimEnd('\u0000', ' ', '\n', '\r', '\t'))
            require(json.optJSONObject("asset")?.optString("version") == "2.0") { "إصدار glTF غير مدعوم" }
            val accessors = json.optJSONArray("accessors")
            val meshes = json.optJSONArray("meshes")
            var primitives = 0
            var vertices = 0L
            var indices = 0L
            val warnings = mutableListOf<String>()
            if (meshes != null) for (i in 0 until meshes.length()) {
                val mesh = meshes.optJSONObject(i) ?: continue
                val ps = mesh.optJSONArray("primitives") ?: continue
                for (j in 0 until ps.length()) {
                    val p = ps.optJSONObject(j) ?: continue
                    primitives++
                    val positionIndex = p.optJSONObject("attributes")?.optInt("POSITION", -1) ?: -1
                    if (positionIndex >= 0 && accessors != null && positionIndex < accessors.length()) {
                        val accessor = accessors.optJSONObject(positionIndex)
                        if (accessor != null && accessor.optString("type") == "VEC3") {
                            val count = accessor.optLong("count", -1)
                            require(count >= 0) { "عدد vertices غير صالح" }
                            vertices += count
                        } else warnings += "Primitive $j: POSITION accessor غير صالح"
                    } else warnings += "Primitive $j: لا يحتوي POSITION قابلاً للقراءة"
                    val index = p.optInt("indices", -1)
                    if (index >= 0 && accessors != null && index < accessors.length()) indices += accessors.optJSONObject(index)?.optLong("count", 0L) ?: 0L
                }
            }
            require(primitives <= 100_000) { "عدد أجزاء المجسمات يتجاوز الحد" }
            require(vertices <= 20_000_000L) { "عدد الرؤوس كبير جداً للاستيراد الآمن" }
            return GlbInfo(version, file.length(), meshes?.length() ?: 0, primitives, vertices, indices,
                json.optJSONArray("materials")?.length() ?: 0,
                json.optJSONArray("nodes")?.length() ?: 0, warnings.distinct())
        }
    }

    private fun readU32(raf: RandomAccessFile): Int {
        val b0 = raf.read(); val b1 = raf.read(); val b2 = raf.read(); val b3 = raf.read()
        require(b3 >= 0) { "نهاية ملف غير متوقعة" }
        return (b0 and 255) or ((b1 and 255) shl 8) or ((b2 and 255) shl 16) or ((b3 and 255) shl 24)
    }
}
