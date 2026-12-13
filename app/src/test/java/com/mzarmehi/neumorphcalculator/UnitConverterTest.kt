package com.mzarmehi.neumorphcalculator

import com.mzarmehi.neumorphcalculator.core.UnitConverter
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class UnitConverterTest {
    @Test fun lengthConversionUsesExactMetricFactors() {
        assertEquals(1500.0, UnitConverter.convert(1.5, "طول", "کیلومتر", "متر"), 1e-9)
        assertEquals(2.54, UnitConverter.convert(1.0, "طول", "اینچ", "سانتی‌متر"), 1e-9)
    }

    @Test fun massConversionUsesExactPoundFactor() {
        assertEquals(0.45359237, UnitConverter.convert(1.0, "وزن", "پوند", "کیلوگرم"), 1e-9)
    }

    @Test fun timeConversionSupportsFractionalValues() {
        assertEquals(150.0, UnitConverter.convert(2.5, "زمان", "دقیقه", "ثانیه"), 1e-9)
    }

    @Test fun volumeConversionUsesLitresAsBase() {
        assertEquals(2500.0, UnitConverter.convert(2.5, "حجم", "لیتر", "میلی‌لیتر"), 1e-9)
    }

    @Test fun areaConversionSupportsHectares() {
        assertEquals(10000.0, UnitConverter.convert(1.0, "مساحت", "هکتار", "متر مربع"), 1e-9)
    }

    @Test fun speedConversionSupportsKilometresPerHour() {
        assertEquals(10.0, UnitConverter.convert(36.0, "سرعت", "کیلومتر بر ساعت", "متر بر ثانیه"), 1e-9)
    }

    @Test fun temperatureConversionUsesAffineFormulaInBothDirections() {
        assertEquals(212.0, UnitConverter.convert(100.0, "دما", "سلسیوس", "فارنهایت"), 1e-9)
        assertEquals(0.0, UnitConverter.convert(32.0, "دما", "فارنهایت", "سلسیوس"), 1e-9)
        assertEquals(0.0, UnitConverter.convert(273.15, "دما", "کلوین", "سلسیوس"), 1e-9)
    }

    @Test fun digitalUnitsDistinguishDecimalAndBinaryPrefixes() {
        assertEquals(1000.0, UnitConverter.convert(1.0, "داده‌های دیجیتال", "مگابایت", "کیلوبایت"), 1e-9)
        assertEquals(1024.0, UnitConverter.convert(1.0, "داده‌های دیجیتال", "مبی‌بایت", "کیبی‌بایت"), 1e-9)
    }

    @Test fun rejectsUnknownCategoriesAndUnits() {
        assertThrows(IllegalArgumentException::class.java) {
            UnitConverter.convert(1.0, "ناموجود", "متر", "کیلومتر")
        }
        assertThrows(IllegalArgumentException::class.java) {
            UnitConverter.convert(1.0, "طول", "متر ناشناخته", "کیلومتر")
        }
    }

    @Test fun rejectsNonFiniteInputAndResults() {
        assertThrows(IllegalArgumentException::class.java) {
            UnitConverter.convert(Double.NaN, "طول", "متر", "کیلومتر")
        }
        assertThrows(IllegalArgumentException::class.java) {
            UnitConverter.convert(Double.POSITIVE_INFINITY, "طول", "متر", "کیلومتر")
        }
    }

    @Test fun rejectsTemperaturesBelowAbsoluteZero() {
        assertThrows(IllegalArgumentException::class.java) {
            UnitConverter.convert(-300.0, "دما", "سلسیوس", "کلوین")
        }
    }
}
