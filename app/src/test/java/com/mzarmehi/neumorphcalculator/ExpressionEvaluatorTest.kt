package com.mzarmehi.neumorphcalculator

import com.mzarmehi.neumorphcalculator.core.ExpressionEvaluator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class ExpressionEvaluatorTest {
    private val evaluator = ExpressionEvaluator()

    @Test fun operatorPrecedence() {
        assertEquals(14.0, evaluator.evaluate("2+3*4"), .000001)
    }

    @Test fun parenthesesAndPower() {
        assertEquals(64.0, evaluator.evaluate("(2+2)^3"), .000001)
    }

    @Test fun exponentiationIsRightAssociative() {
        assertEquals(512.0, evaluator.evaluate("2^3^2"), .000001)
    }

    @Test fun unaryMinusHasLowerPrecedenceThanPower() {
        assertEquals(-4.0, evaluator.evaluate("-2^2"), .000001)
        assertEquals(4.0, evaluator.evaluate("(-2)^2"), .000001)
    }

    @Test fun negativeExponentIsAccepted() {
        assertEquals(.25, evaluator.evaluate("2^-2"), .000001)
    }

    @Test fun scientificNotationIsSupportedWithoutBreakingEulerConstant() {
        assertEquals(1e-15, evaluator.evaluate("1e-15"), 1e-20)
        assertEquals(2000.0, evaluator.evaluate("2e3"), .000001)
        assertEquals(150.0, evaluator.evaluate("1.5E+2"), .000001)
        assertEquals(2.0 * Math.E, evaluator.evaluate("2e"), .000001)
    }

    @Test fun implicitMultiplicationWithParentheses() {
        assertEquals(14.0, evaluator.evaluate("2(3+4)"), .000001)
    }

    @Test fun implicitMultiplicationWithFunctions() {
        assertEquals(1.0, evaluator.evaluate("2sin(30)"), .000001)
    }

    @Test fun percentage() {
        assertEquals(2.0, evaluator.evaluate("200*1%"), .000001)
    }

    @Test fun degreeTrig() {
        assertEquals(1.0, evaluator.evaluate("sin(90)"), .000001)
    }

    @Test fun radianTrig() {
        assertEquals(1.0, evaluator.evaluate("sin(pi/2)", degrees = false), .000001)
    }

    @Test fun inverseTrigReturnsSelectedAngleUnit() {
        assertEquals(90.0, evaluator.evaluate("asin(1)"), .000001)
        assertEquals(Math.PI / 2.0, evaluator.evaluate("asin(1)", degrees = false), .000001)
    }

    @Test fun scientificFunctionsCanBeNested() {
        assertEquals(6.0, evaluator.evaluate("sqrt(abs(-9))+log(100)+ln(e)"), .000001)
    }

    @Test fun unicodeMinusAccepted() {
        assertEquals(5.0, evaluator.evaluate("8−3"), .000001)
    }

    @Test fun persianAndArabicDigitsAreAccepted() {
        assertEquals(15.0, evaluator.evaluate("۱۲+۳"), .000001)
        assertEquals(14.0, evaluator.evaluate("١٢٫٥+١٫٥"), .000001)
    }

    @Test fun verySmallFiniteResultsAreNotRoundedToZero() {
        assertEquals(1e-15, evaluator.evaluate("1/1000000000000000"), 1e-20)
    }

    @Test fun veryLargeFiniteResultsRemainFinite() {
        assertEquals(1e300, evaluator.evaluate("10^300"), 1e285)
    }

    @Test fun tangentAtVerticalAsymptoteIsRejected() {
        assertThrows(ArithmeticException::class.java) { evaluator.evaluate("tan(90)") }
    }

    @Test fun invalidScientificDomainsAreRejected() {
        assertThrows(ArithmeticException::class.java) { evaluator.evaluate("sqrt(-1)") }
        assertThrows(ArithmeticException::class.java) { evaluator.evaluate("ln(0)") }
    }

    @Test fun overflowIsRejected() {
        assertThrows(ArithmeticException::class.java) { evaluator.evaluate("10^400") }
    }

    @Test fun divisionByZeroRejected() {
        assertThrows(ArithmeticException::class.java) { evaluator.evaluate("5/0") }
    }

    @Test fun trailingInputRejected() {
        assertThrows(IllegalArgumentException::class.java) { evaluator.evaluate("2+3abc") }
    }
}
