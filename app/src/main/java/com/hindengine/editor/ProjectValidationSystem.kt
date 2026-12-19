package com.hindengine.editor

import java.io.File
data class ValidationIssue(val severity:String,val path:String,val message:String)
data class ValidationReport(val files:Int,val bytes:Long,val issues:List<ValidationIssue>){val canPackage get()=issues.none{it.severity=="ERROR"}}
object ProjectValidationSystem {private val forbidden=setOf(".apk",".dex",".so.tmp")
    fun validate(root:File,maxBytes:Long=2L*1024*1024*1024):ValidationReport {if(!root.isDirectory)return ValidationReport(0,0,listOf(ValidationIssue("ERROR",".","مجلد المشروع غير موجود")));var count=0;var bytes=0L;val issues=mutableListOf<ValidationIssue>();root.walkTopDown().filter{it.isFile}.forEach{f->count++;bytes+=f.length();val rel=f.relativeTo(root).invariantSeparatorsPath;if(f.name.startsWith(".")&&f.name==".DS_Store")issues+=ValidationIssue("WARNING",rel,"ملف نظام غير مطلوب");if(f.extension.lowercase() in forbidden)issues+=ValidationIssue("WARNING",rel,"ملف ناتج قديم داخل المصدر");if(bytes>maxBytes)issues+=ValidationIssue("ERROR",rel,"حجم المشروع تجاوز الحد المحدد")};if(!File(root,"hind.json").exists())issues+=ValidationIssue("WARNING","hind.json","ملف تعريف HIND غير موجود");return ValidationReport(count,bytes,issues.distinct())}
}
