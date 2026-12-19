# HIND ENGINE Lite 11.0.0 — تقرير المراحل 114–163

هذه الدفعة تضيف 50 وحدة Kotlin مستقلة ضمن مساحة أسماء `com.hindengine.editor`. الوحدات مصممة لتكون نواة قابلة لإعادة الاستخدام في المحرر والـruntime. تم إبقاء المراحل السابقة كما هي.

## قائمة المراحل

| المرحلة | الوحدة | الوظيفة الفعلية |
|---:|---|---|
| 114 | AssetPathPolicy | تطبيع مسارات الأصول ورفض المسارات المطلقة وعبور المجلدات ومحارف التحكم |
| 115 | AssetId | معرف أصل مضبوط والتحويل من مسار آمن |
| 116 | AssetMetadata | بيانات وصفية للأصل مع تحقق من الحقول |
| 117 | ImportLimits | حدود حجم الملف والرؤوس والفهارس والصور |
| 118 | ImportReport | تقرير نتائج الاستيراد والتحذيرات والأخطاء |
| 119 | MeshVertex | تمثيل vertex بالموقع والـnormal والـUV |
| 120 | MeshDataValidation | التحقق من عدد الرؤوس والفهارس والمثلثات |
| 121 | MeshNormals | تطبيع normals وتوليدها من المثلثات والفهارس |
| 122 | MeshTangents | إنشاء tangent متعامد مبدئي انطلاقاً من normal |
| 123 | MeshUvTransform | إزاحة وتحجيم وتدوير إحداثيات UV |
| 124 | MeshWinding | عكس ترتيب رؤوس المثلثات |
| 125 | MeshSubmesh | نطاقات submesh والتحقق من عدم تداخلها أو تجاوزها |
| 126 | MeshLod | اختيار مستوى تفاصيل LOD حسب تغطية الشاشة |
| 127 | MeshBoundsSphere | حدود كروية واختبار تقاطع ومسافة |
| 128 | MeshRaycast | اختبار تقاطع شعاع مع مثلث بطريقة Möller–Trumbore |
| 129 | MeshBvh | بنية عقد BVH والتحقق من مؤشرات الأبناء |
| 130 | MaterialFactors | معاملات لون أساسي وmetallic وroughness وemissive مع حدود صحيحة |
| 131 | MaterialBlend | أنماط المزج وتصنيف المواد الشفافة |
| 132 | MaterialQueue | ترتيب عناصر الرسم بحسب الشفافية والعمق |
| 133 | TextureDescriptor | وصف أبعاد الخامة وقنواتها وحجمها التقريبي |
| 134 | TextureBudget | ميزانية ذاكرة للخامات مع إخلاء LRU مبسط |
| 135 | TextureMip | توليد تسلسل أبعاد mip levels |
| 136 | TextureSampler | إعدادات الالتفاف والترشيح والتحقق منها |
| 137 | ShaderVariantKey | مفتاح ثابت لتجميع خصائص shader variants |
| 138 | ShaderUniformLayout | وصف uniform slots والتحقق من الأسماء والمواقع المكررة |
| 139 | RenderState | حالة depth/culling/blend/wireframe ومقارنة التوافق |
| 140 | RenderLayer | طبقات رسم مرتبة وثابتة |
| 141 | RenderSort | ترتيب أوامر الرسم بحسب الطبقة والحالة والعمق |
| 142 | CameraOrbit | دوران كاميرا المحرر وضبط pitch وzoom |
| 143 | CameraFrustum | اختبار ظهور sphere bounds عبر مستويات frustum |
| 144 | Projection | إنشاء مصفوفة perspective مع تحقق من المدخلات |
| 145 | SceneUuid | التحقق من UUID وفق نمط RFC 4122 |
| 146 | SceneHierarchy | التحقق من المعرّفات والآباء والدورات في hierarchy |
| 147 | SceneTransform | متجهات وتحويلات موحدة وكشف scale الصفري |
| 148 | SceneDiff | استخراج الإضافات والحذف والتغييرات بين خريطتي مشهد |
| 149 | ScenePatch | تطبيق تغييرات scene diff على نسخة من البيانات |
| 150 | PrefabOverrides | دمج overrides مع القيم الافتراضية للـprefab |
| 151 | ComponentSchema | تعريف مخطط مكونات وحقول ذات أنواع محددة |
| 152 | ComponentValidation | التحقق من الحقول المطلوبة وأنواع القيم |
| 153 | ScriptManifest | وصف نقطة دخول السكربت وإصدار API والصلاحيات المطلوبة |
| 154 | ScriptPermissions | قائمة سماح لصلاحيات السكربت ورفض الصلاحيات غير المعروفة |
| 155 | InputDeadzone | deadzone مع إعادة تحجيم المجال المتبقي |
| 156 | InputRepeat | توقيت ضغط مستمر مع تأخير أولي وفاصل تكرار |
| 157 | ActionMap | ربط الأفعال بأجهزة الإدخال وكشف تعارض الأزرار |
| 158 | FixedUpdate | تجميع الزمن وتحديد عدد خطوات الفيزياء وإسقاط التراكم الزائد |
| 159 | TimeScale | إبطاء/تسريع زمن اللعبة ضمن مجال آمن |
| 160 | PhysicsMaterialCombine | دمج معاملات الاحتكاك/الارتداد بأوضاع average/min/max/multiply |
| 161 | CollisionFilter | تصفية التصادم عبر layer وmask ثنائيين |
| 162 | SpatialGrid | شبكة مكانية لتخزين العناصر والاستعلام عن الخلايا القريبة |
| 163 | DeterministicRandom | مولد أرقام حتمية قابلة لإعادة الإنتاج من seed |

## الاختبارات التي نُفذت

شُغّل `scripts_run_core_tests.sh` وكانت النتيجة:

- `PASS: 6 core integration tests` للمراحل 104–109.
- `SceneAssetReference: 10 assertions passed` لاختبارات أمان مسارات الأصول.
- `PASS: 50 phase modules, 50 integration assertions` للمراحل 114–163.

كل ملفات المراحل 114–163 جُمعت باستخدام Kotlin compiler المتاح، وشغّل اختبار تكامل واحد على الأقل لكل وحدة.

## ما لم يتم ادعاؤه

- هذه الوحدات نواة برمجية مستقلة، وليست كلها موصولة بعد بأزرار وواجهات المحرر أو Game View.
- إضافة MeshVertex وUV وnormal utilities لا تعني أن GLB renderer الحالي بدأ بعرض textures أو PBR؛ مسار GLB الحالي لم يتغير في هذه الدفعة.
- tangent المولّد من normal وحده tangent تقريبي، وليس بديلاً عن حساب tangent الصحيح من UVs.
- BVH هنا يوفر نموذج عقد وفحص بنية، وليس باني BVH كامل أو مسار تسريع raycast متكاملاً.
- لا يوجد ادعاء بدعم FBX أو GLTF النصي أو تصدير APK لعبة مستقلة.
- لم يتوفر Android SDK أو Gradle في بيئة العمل؛ لذلك لم يتم بناء APK أو اختبار واجهة Android أو OpenGL على الجهاز.

## طريقة إعادة الاختبار

من مجلد المشروع شغّل:

```bash
bash scripts_run_core_tests.sh
```

هذا يشغّل اختبارات النواة السابقة، واختبار أمان المسارات، واختبار المراحل الخمسين الجديدة.
