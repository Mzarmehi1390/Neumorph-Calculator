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
        "Length" to listOf(
            UnitDefinition("Metre", 1.0),
            UnitDefinition("Kilometre", 1_000.0),
            UnitDefinition("Centimetre", 0.01),
            UnitDefinition("Millimetre", 0.001),
            UnitDefinition("Mile", 1_609.344),
            UnitDefinition("Foot", 0.3048),
            UnitDefinition("Inch", 0.0254),
            UnitDefinition("Yard", 0.9144),
            UnitDefinition("Nautical mile", 1_852.0),
            UnitDefinition("Micrometre", 1e-6),
            UnitDefinition("Nanometre", 1e-9)
        ),
        "Weight" to listOf(
            UnitDefinition("Kilogram", 1.0),
            UnitDefinition("Gram", 0.001),
            UnitDefinition("Milligram", 1e-6),
            UnitDefinition("Tonne", 1_000.0),
            UnitDefinition("Pound", 0.45359237),
            UnitDefinition("Ounce", 0.028349523125)
        ),
        "Time" to listOf(
            UnitDefinition("Second", 1.0),
            UnitDefinition("Millisecond", 0.001),
            UnitDefinition("Minute", 60.0),
            UnitDefinition("Hour", 3_600.0),
            UnitDefinition("Day", 86_400.0),
            UnitDefinition("Week", 604_800.0)
        ),
        "Volume" to listOf(
            UnitDefinition("Cubic metre", 1_000.0),
            UnitDefinition("Litre", 1.0),
            UnitDefinition("Millilitre", 0.001),
            UnitDefinition("سانتی‌Cubic metre", 0.001),
            UnitDefinition("US gallon", 3.785411784),
            UnitDefinition("US fluid ounce", 0.0295735295625)
        ),
        "Area" to listOf(
            UnitDefinition("Square metre", 1.0),
            UnitDefinition("Square kilometre", 1_000_000.0),
            UnitDefinition("Square centimetre", 0.0001),
            UnitDefinition("Hectare", 10_000.0),
            UnitDefinition("Acre", 4_046.8564224),
            UnitDefinition("Square foot", 0.09290304)
        ),
        "Speed" to listOf(
            UnitDefinition("Metre per second", 1.0),
            UnitDefinition("Kilometre per hour", 1.0 / 3.6),
            UnitDefinition("Mile per hour", 0.44704),
            UnitDefinition("Knot", 0.5144444444444445),
            UnitDefinition("Foot per second", 0.3048)
        ),
        "Temperature" to listOf(
            UnitDefinition("Celsius", 1.0),
            UnitDefinition("Fahrenheit", 5.0 / 9.0, -32.0 * 5.0 / 9.0),
            UnitDefinition("Kelvin", 1.0, -273.15)
        ),
        "Digital data" to listOf(
            UnitDefinition("Bit", 1.0),
            UnitDefinition("Byte", 8.0),
            UnitDefinition("Kilobyte", 8_000.0),
            UnitDefinition("Megabyte", 8_000_000.0),
            UnitDefinition("Gigabyte", 8_000_000_000.0),
            UnitDefinition("Terabyte", 8_000_000_000_000.0),
            UnitDefinition("Kibibyte", 8.0 * 1_024.0),
            UnitDefinition("Mebibyte", 8.0 * 1_048_576.0),
            UnitDefinition("Gibibyte", 8.0 * 1_073_741_824.0),
            UnitDefinition("Tebibyte", 8.0 * 1_099_511_627_776.0)
        )
    )

    val categories: List<String> = definitions.keys.toList()

    fun unitsFor(category: String): List<String> =
        definitions[category]?.map(UnitDefinition::label)
            ?: throw IllegalArgumentException("Invalid category")

    fun convert(value: Double, category: String, from: String, to: String): Double {
        require(value.isFinite()) { "مقدار باید عددی مTonneاهی باشد" }
        val units = definitions[category]
            ?: throw IllegalArgumentException("Invalid category")
        val source = units.firstOrNull { it.label == from }
            ?: throw IllegalArgumentException("Invalid source unit")
        val target = units.firstOrNull { it.label == to }
            ?: throw IllegalArgumentException("Invalid target unit")

        val baseValue = value * source.factorToBase + source.offsetToBase
        if (category == "Temperature" && baseValue < -273.15) {
            throw IllegalArgumentException("Temperature نمی‌تواند کMetre از صفر مطلق باشد")
        }
        val result = (baseValue - target.offsetToBase) / target.factorToBase
        if (!result.isFinite()) throw ArithmeticException("Conversion result is out of range")
        return if (result == 0.0) 0.0 else result
    }
}
