package com.mzarmehi.neumorphcalculator.core

/**
 * Converts values through a canonical base unit. Temperature uses an affine
 * transform to Celsius; all other categories use multiplicative factors.
 */
object UnitConverter {
    private data class UnitDefinition(
        val label: String,
        val factorToBase: Double,
        val offsetToBase: Double = 0.0
    )

    private val definitions: Map<String, List<UnitDefinition>> = linkedMapOf(
        "طول" to listOf(
            UnitDefinition("متر", 1.0),
            UnitDefinition("کیلومتر", 1_000.0),
            UnitDefinition("سانتی‌متر", 0.01),
            UnitDefinition("میلی‌متر", 0.001),
            UnitDefinition("مایل", 1_609.344),
            UnitDefinition("فوت", 0.3048),
            UnitDefinition("اینچ", 0.0254),
            UnitDefinition("یارد", 0.9144),
            UnitDefinition("مایل دریایی", 1_852.0),
            UnitDefinition("میکرومتر", 1e-6),
            UnitDefinition("نانومتر", 1e-9)
        ),
        "وزن" to listOf(
            UnitDefinition("کیلوگرم", 1.0),
            UnitDefinition("گرم", 0.001),
            UnitDefinition("میلی‌گرم", 1e-6),
            UnitDefinition("تن", 1_000.0),
            UnitDefinition("پوند", 0.45359237),
            UnitDefinition("اونس", 0.028349523125)
        ),
        "زمان" to listOf(
            UnitDefinition("ثانیه", 1.0),
            UnitDefinition("میلی‌ثانیه", 0.001),
            UnitDefinition("دقیقه", 60.0),
            UnitDefinition("ساعت", 3_600.0),
            UnitDefinition("روز", 86_400.0),
            UnitDefinition("هفته", 604_800.0)
        ),
        "حجم" to listOf(
            UnitDefinition("متر مکعب", 1_000.0),
            UnitDefinition("لیتر", 1.0),
            UnitDefinition("میلی‌لیتر", 0.001),
            UnitDefinition("سانتی‌متر مکعب", 0.001),
            UnitDefinition("گالن آمریکایی", 3.785411784),
            UnitDefinition("اونس سیال آمریکایی", 0.0295735295625)
        ),
        "مساحت" to listOf(
            UnitDefinition("متر مربع", 1.0),
            UnitDefinition("کیلومتر مربع", 1_000_000.0),
            UnitDefinition("سانتی‌متر مربع", 0.0001),
            UnitDefinition("هکتار", 10_000.0),
            UnitDefinition("آکر", 4_046.8564224),
            UnitDefinition("فوت مربع", 0.09290304)
        ),
        "سرعت" to listOf(
            UnitDefinition("متر بر ثانیه", 1.0),
            UnitDefinition("کیلومتر بر ساعت", 1.0 / 3.6),
            UnitDefinition("مایل بر ساعت", 0.44704),
            UnitDefinition("گره", 0.5144444444444445),
            UnitDefinition("فوت بر ثانیه", 0.3048)
        ),
        "دما" to listOf(
            UnitDefinition("سلسیوس", 1.0),
            UnitDefinition("فارنهایت", 5.0 / 9.0, -32.0 * 5.0 / 9.0),
            UnitDefinition("کلوین", 1.0, -273.15)
        ),
        "داده‌های دیجیتال" to listOf(
            UnitDefinition("بیت", 1.0),
            UnitDefinition("بایت", 8.0),
            UnitDefinition("کیلوبایت", 8_000.0),
            UnitDefinition("مگابایت", 8_000_000.0),
            UnitDefinition("گیگابایت", 8_000_000_000.0),
            UnitDefinition("ترابایت", 8_000_000_000_000.0),
            UnitDefinition("کیبی‌بایت", 8.0 * 1_024.0),
            UnitDefinition("مبی‌بایت", 8.0 * 1_048_576.0),
            UnitDefinition("گیبی‌بایت", 8.0 * 1_073_741_824.0),
            UnitDefinition("تیبی‌بایت", 8.0 * 1_099_511_627_776.0)
        )
    )

    val categories: List<String> = definitions.keys.toList()

    fun unitsFor(category: String): List<String> =
        definitions[category]?.map(UnitDefinition::label)
            ?: throw IllegalArgumentException("دسته‌بندی نامعتبر است")

    fun convert(value: Double, category: String, from: String, to: String): Double {
        require(value.isFinite()) { "مقدار باید عددی متناهی باشد" }
        val units = definitions[category]
            ?: throw IllegalArgumentException("دسته‌بندی نامعتبر است")
        val source = units.firstOrNull { it.label == from }
            ?: throw IllegalArgumentException("واحد مبدأ نامعتبر است")
        val target = units.firstOrNull { it.label == to }
            ?: throw IllegalArgumentException("واحد مقصد نامعتبر است")

        val baseValue = value * source.factorToBase + source.offsetToBase
        if (category == "دما" && baseValue < -273.15) {
            throw IllegalArgumentException("دما نمی‌تواند کمتر از صفر مطلق باشد")
        }
        val result = (baseValue - target.offsetToBase) / target.factorToBase
        if (!result.isFinite()) throw ArithmeticException("نتیجه تبدیل خارج از محدوده است")
        return if (result == 0.0) 0.0 else result
    }
}
