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

    @Test fun unicodeMinusAccepted() {
        assertEquals(5.0, evaluator.evaluate("8−3"), .000001)
    }

    @Test fun divisionByZeroRejected() {
        assertThrows(ArithmeticException::class.java) { evaluator.evaluate("5/0") }
    }

    @Test fun trailingInputRejected() {
        assertThrows(IllegalArgumentException::class.java) { evaluator.evaluate("2+3abc") }
    }
}
