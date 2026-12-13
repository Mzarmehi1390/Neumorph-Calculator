package com.mzarmehi.neumorphcalculator

import com.mzarmehi.neumorphcalculator.core.UnitConverter
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class UnitConverterTest {
    @Test fun lengthConversionUsesExactMetricFactors() {
        assertEquals(1500.0, UnitConverter.convert(1.5, "Length", "Kilometre", "Metre"), 1e-9)
        assertEquals(2.54, UnitConverter.convert(1.0, "Length", "Inch", "Centimetre"), 1e-9)
    }

    @Test fun massConversionUsesExactPoundFactor() {
        assertEquals(0.45359237, UnitConverter.convert(1.0, "Weight", "Pound", "Kilogram"), 1e-9)
    }

    @Test fun timeConversionSupportsFractionalValues() {
        assertEquals(150.0, UnitConverter.convert(2.5, "Time", "Minute", "Second"), 1e-9)
    }

    @Test fun volumeConversionUsesLitresAsBase() {
        assertEquals(2500.0, UnitConverter.convert(2.5, "Volume", "Litre", "Millilitre"), 1e-9)
    }

    @Test fun areaConversionSupportsHectares() {
        assertEquals(10000.0, UnitConverter.convert(1.0, "Area", "Hectare", "Square metre"), 1e-9)
    }

    @Test fun speedConversionSupportsKilometresPerHour() {
        assertEquals(10.0, UnitConverter.convert(36.0, "Speed", "Kilometre per hour", "Metre per second"), 1e-9)
    }

    @Test fun temperatureConversionUsesAffineFormulaInBothDirections() {
        assertEquals(212.0, UnitConverter.convert(100.0, "Temperature", "Celsius", "Fahrenheit"), 1e-9)
        assertEquals(0.0, UnitConverter.convert(32.0, "Temperature", "Fahrenheit", "Celsius"), 1e-9)
        assertEquals(0.0, UnitConverter.convert(273.15, "Temperature", "Kelvin", "Celsius"), 1e-9)
    }

    @Test fun digitalUnitsDistinguishDecimalAndBinaryPrefixes() {
        assertEquals(1000.0, UnitConverter.convert(1.0, "Digital data", "Megabyte", "Kilobyte"), 1e-9)
        assertEquals(1024.0, UnitConverter.convert(1.0, "Digital data", "Mebibyte", "Kibibyte"), 1e-9)
    }

    @Test fun rejectsUnknownCategoriesAndUnits() {
        assertThrows(IllegalArgumentException::class.java) {
            UnitConverter.convert(1.0, "Unknown", "Metre", "Kilometre")
        }
        assertThrows(IllegalArgumentException::class.java) {
            UnitConverter.convert(1.0, "Length", "Unknown metre", "Kilometre")
        }
    }

    @Test fun rejectsNonFiniteInputAndResults() {
        assertThrows(IllegalArgumentException::class.java) {
            UnitConverter.convert(Double.NaN, "Length", "Metre", "Kilometre")
        }
        assertThrows(IllegalArgumentException::class.java) {
            UnitConverter.convert(Double.POSITIVE_INFINITY, "Length", "Metre", "Kilometre")
        }
    }

    @Test fun rejectsTemperaturesBelowAbsoluteZero() {
        assertThrows(IllegalArgumentException::class.java) {
            UnitConverter.convert(-300.0, "Temperature", "Celsius", "Kelvin")
        }
    }
}
