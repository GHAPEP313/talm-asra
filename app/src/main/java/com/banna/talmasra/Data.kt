package com.banna.talmasra

data class Item(val title: String, val subtitle: String, val tag: String, val category: String)
data class Cat(val name: String)

object D {
    const val APP_NAME = "تعلم أسرع"
    const val TAGLINE = "تعلّم مهارة جديدة بخطوات قصيرة"
    const val BADGE = "تعليم ودورات"
    const val SEARCH_HINT = "ابحث في تعلم أسرع"
    const val ALL_LABEL = "الكل"
    const val EMPTY = "ما في نتائج مطابقة. جرّب كلمة تانية."
    const val BROWSE_TITLE = "تصفّح الأقسام"
    const val BROWSE_SUB = "اختر قسم لعرض تفاصيله"
    const val COUNT_LABEL = "@@N@@ عنصر"
    const val NAV_HOME = "الرئيسية"
    const val NAV_BROWSE = "التصفح"
    const val NAV_ACCOUNT = "حسابي"
    const val NOTIF_LABEL = "الإشعارات"
    const val NOTIF_SUB = "تنبيهات العروض والجديد"
    const val ABOUT_LABEL = "عن التطبيق"
    const val ABOUT_BODY = "تعلم أسرع — تعلّم مهارة جديدة بخطوات قصيرة"
    const val VERSION = "الإصدار 1.0"
    const val OK = "تم"
    const val FOOTER = "صُنع بواسطة بنّاء"

    val CATS = listOf(
        Cat("الكل"),
        Cat("مبتدئ"),
        Cat("شهادات")
    )

    val ITEMS = listOf(
        Item("أساسيات التصميم", "١٢ درس، ساعة ونصف", "مجاني", "الكل"),
        Item("البرمجة من الصفر", "٢٤ درس، ٤ ساعات", "مبتدئ", "مبتدئ"),
        Item("التسويق الرقمي", "١٨ درس", "متوسط", "شهادات"),
        Item("المحاسبة العملية", "٢٠ درس", "متقدم", "الكل"),
        Item("الإنجليزية اليومية", "٣٠ درس، صوت", "مبتدئ", "مبتدئ"),
        Item("تحليل البيانات", "٢٢ درس", "متوسط", "شهادات")
    )
}
