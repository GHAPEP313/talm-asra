# تعلم أسرع

تعلّم مهارة جديدة بخطوات قصيرة

تطبيق أندرويد جاهز، مبني بـ[بنّاء](https://github.com).

- **النوع:** تعليم ودورات
- **اللون:** فيروزي
- **الشكل:** زوايا حادة
- **الخلفية:** داكن صلب

## البناء

كل مرة تنرفع فيها تعديلات على `main`، GitHub Actions بتبني APK وبتخزّنه كمخرَج (artifact) باسم `apk`.
لتشغيل البناء يدوياً: تبويب Actions ← Build APK ← Run workflow.

## التشغيل محلياً

```bash
gradle assembleDebug
```

الملف الناتج: `app/build/outputs/apk/debug/app-debug.apk`
