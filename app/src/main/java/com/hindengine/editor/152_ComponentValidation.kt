package com.hindengine.editor

object ComponentValidation { fun validate(schema:ComponentSchema,values:Map<String,Any?>):List<String> { val errors=mutableListOf<String>();schema.fields.forEach{f->val v=values[f.name];if(v==null){if(f.required)errors+="missing:${f.name}"}else{val ok=when(f.type){"bool"->v is Boolean;"int"->v is Int;"float"->v is Float||v is Double;"string"->v is String;"vec2"->v is List<*> && v.size==2;"vec3"->v is List<*> && v.size==3;"color"->v is String&&v.matches(Regex("#[0-9a-fA-F]{6}([0-9a-fA-F]{2})?"));else->false};if(!ok)errors+="type:${f.name}"}};return errors } }
