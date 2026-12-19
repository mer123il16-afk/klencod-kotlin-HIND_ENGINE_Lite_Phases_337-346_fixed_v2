package com.hindengine.editor

import org.json.JSONObject
import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.max
import kotlin.math.min

/** Loads triangle POSITION data from a self-contained GLB 2.0 file for the mobile preview renderer. */
data class PreviewMesh(val vertices: FloatArray, val sourceName: String, val primitiveCount: Int)

object GlbMeshLoader {
    private const val MAGIC = 0x46546C67
    private const val JSON = 0x4E4F534A
    private const val BIN = 0x004E4942

    fun load(file: File): PreviewMesh {
        require(file.length() <= 64L * 1024L * 1024L) { "حجم المعاينة يتجاوز 64MB على الهاتف" }
        val bytes = file.readBytes()
        require(bytes.size >= 20) { "ملف GLB غير مكتمل" }
        val header = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
        require(header.int == MAGIC && header.int == 2) { "يتطلب GLB 2.0" }
        require(header.int == bytes.size) { "حجم GLB غير مطابق" }
        var json: JSONObject? = null
        var bin: ByteArray? = null
        while (header.remaining() >= 8) {
            val length = header.int
            val type = header.int
            require(length >= 0 && length <= header.remaining()) { "كتلة GLB تالفة" }
            val chunk = ByteArray(length); header.get(chunk)
            when (type) {
                JSON -> json = JSONObject(String(chunk, Charsets.UTF_8).trimEnd('\u0000',' ','\n','\r','\t'))
                BIN -> bin = chunk
            }
        }
        val root = requireNotNull(json) { "كتلة JSON غير موجودة" }
        val binary = requireNotNull(bin) { "كتلة BIN غير موجودة. هذا العارض يتطلب GLB مدمجاً" }
        val views = root.optJSONArray("bufferViews") ?: error("bufferViews غير موجودة")
        val accessors = root.optJSONArray("accessors") ?: error("accessors غير موجودة")
        val meshes = root.optJSONArray("meshes") ?: error("لا توجد meshes")
        val output = ArrayList<Float>(min(2_000_000, meshes.length() * 900))
        var primitiveCount = 0
        for (mi in 0 until meshes.length()) {
            val mesh = meshes.optJSONObject(mi) ?: continue
            val primitives = mesh.optJSONArray("primitives") ?: continue
            for (pi in 0 until primitives.length()) {
                val primitive = primitives.optJSONObject(pi) ?: continue
                require(primitive.optInt("mode", 4) == 4) { "يدعم العارض حالياً المثلثات فقط" }
                val posIndex = primitive.optJSONObject("attributes")?.optInt("POSITION", -1) ?: -1
                require(posIndex in 0 until accessors.length()) { "POSITION غير موجود" }
                val accessor = accessors.getJSONObject(posIndex)
                require(accessor.optString("type") == "VEC3" && accessor.optInt("componentType") == 5126) { "إحداثيات POSITION يجب أن تكون FLOAT VEC3" }
                val viewIndex = accessor.optInt("bufferView", -1)
                require(viewIndex in 0 until views.length()) { "bufferView للإحداثيات غير صالح" }
                val view = views.getJSONObject(viewIndex)
                val base = view.optInt("byteOffset", 0) + accessor.optInt("byteOffset", 0)
                val stride = view.optInt("byteStride", 12)
                val count = accessor.optInt("count", 0)
                require(count in 1..500_000 && stride >= 12) { "بيانات vertices غير صالحة أو كبيرة" }
                val positions = FloatArray(count * 3)
                val data = ByteBuffer.wrap(binary).order(ByteOrder.LITTLE_ENDIAN)
                for (v in 0 until count) {
                    val offset = base + v * stride
                    require(offset >= 0 && offset + 12 <= binary.size) { "إحداثيات خارج كتلة BIN" }
                    positions[v*3] = data.getFloat(offset)
                    positions[v*3+1] = data.getFloat(offset+4)
                    positions[v*3+2] = data.getFloat(offset+8)
                }
                val indexAccessor = primitive.optInt("indices", -1)
                if (indexAccessor >= 0) {
                    require(indexAccessor < accessors.length()) { "Accessor الفهارس غير صالح" }
                    val ia = accessors.getJSONObject(indexAccessor)
                    val iv = ia.optInt("bufferView", -1)
                    require(iv in 0 until views.length()) { "BufferView الفهارس غير صالح" }
                    val iView = views.getJSONObject(iv)
                    val component = ia.optInt("componentType")
                    val itemSize = when(component) { 5121 -> 1; 5123 -> 2; 5125 -> 4; else -> error("نوع الفهارس غير مدعوم") }
                    val start = iView.optInt("byteOffset",0) + ia.optInt("byteOffset",0)
                    val n = ia.optInt("count",0)
                    require(n in 1..6_000_000 && n % 3 == 0) { "عدد الفهارس غير صالح للمثلثات" }
                    for (k in 0 until n) {
                        val off = start + k * itemSize
                        require(off >= 0 && off + itemSize <= binary.size) { "فهرس خارج كتلة BIN" }
                        val idx = when(component) { 5121 -> data.get(off).toInt() and 255; 5123 -> data.getShort(off).toInt() and 65535; else -> data.getInt(off) }
                        require(idx in 0 until count) { "فهرس vertex خارج الحدود" }
                        output.add(positions[idx*3]); output.add(positions[idx*3+1]); output.add(positions[idx*3+2])
                    }
                } else {
                    require(count % 3 == 0) { "عدد vertices ليس مضاعفاً للثلاثة" }
                    for (value in positions) output.add(value)
                }
                primitiveCount++
                require(output.size <= 1_500_000) { "المجسم أكبر من حد المعاينة" }
            }
        }
        require(output.isNotEmpty()) { "لم يتم العثور على مثلثات قابلة للعرض" }
        var minX=Float.POSITIVE_INFINITY; var minY=minX; var minZ=minX
        var maxX=Float.NEGATIVE_INFINITY; var maxY=maxX; var maxZ=maxX
        for (i in output.indices step 3) { minX=min(minX,output[i]); maxX=max(maxX,output[i]); minY=min(minY,output[i+1]); maxY=max(maxY,output[i+1]); minZ=min(minZ,output[i+2]); maxZ=max(maxZ,output[i+2]) }
        val cx=(minX+maxX)/2f; val cy=(minY+maxY)/2f; val cz=(minZ+maxZ)/2f
        val extent=max(maxX-minX,max(maxY-minY,maxZ-minZ)).coerceAtLeast(0.0001f)
        val scale=4f/extent
        val normalized=FloatArray(output.size)
        for (i in output.indices step 3) { normalized[i]=(output[i]-cx)*scale; normalized[i+1]=(output[i+1]-cy)*scale; normalized[i+2]=(output[i+2]-cz)*scale }
        return PreviewMesh(normalized,file.name,primitiveCount)
    }
}
