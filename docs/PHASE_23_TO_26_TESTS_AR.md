# اختبارات المراحل 23–26

## اختبارات منطقية منفذة
- CharacterMotor: اختبار الحركة للأمام مع اتجاه كاميرا صفر، والقفز والجاذبية؛ تحقق أن Z يتغير باتجاه الأمام وأن Y لا ينخفض تحت مستوى الأرض.
- FollowCamera: تحقق أن كاميرا TPS تقع خلف اللاعب.
- CollisionWorld: تحقق من اكتشاف تداخل صندوقين AABB عند تفعيل BoxCollider / RigidBody.
- نتيجة اختبار Kotlin مستقل: `PASS: character movement/jump, follow camera pose, AABB overlap`.

## لم تُختبر بعد
- دورة حفظ/تحميل JSON على Android runtime الفعلي؛ تمت مراجعة التنفيذ فقط.
- تكامل واجهة Android بالكامل وبناء APK؛ لا يتوفر Android SDK أو Gradle Wrapper في بيئة العمل الحالية.
- إدخال لمس مباشر للاعب داخل Game View.

## تجربة يدوية بعد البناء
1. افتح `examples/FPS_Runtime_Demo/FPS_Runtime_Demo.hscene` من المحرر.
2. اضغط `Character Test` لمشاهدة نتيجة حركة اللاعب وحساب وضعية الكاميرا.
3. اضغط `Collision Scan` لفحص الصناديق المتداخلة.
4. افتح `Runtime Save / Load` ثم احفظ Slot 1.
5. غيّر المشهد أو حالة اللاعب، ثم حمّل Slot 1 لمراجعة استعادة البيانات.
