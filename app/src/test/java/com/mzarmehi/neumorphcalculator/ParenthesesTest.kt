package com.mzarmehi.neumorphcalculator

import com.mzarmehi.neumorphcalculator.core.Parentheses
import org.junit.Assert.assertEquals
import org.junit.Test

class ParenthesesTest {
    @Test fun opensOnEmptyExpression() {
        assertEquals("(", Parentheses.nextToken(""))
    }

    @Test fun opensAfterPlainNumber() {
        assertEquals("(", Parentheses.nextToken("12"))
    }

    @Test fun closesInsideOpenGroup() {
        assertEquals(")", Parentheses.nextToken("2(3+4"))
        assertEquals(")", Parentheses.nextToken("sin(30"))
    }

    @Test fun opensAfterTrailingOperator() {
        assertEquals("(", Parentheses.nextToken("2+"))
        assertEquals("(", Parentheses.nextToken("(2+"))
    }

    @Test fun opensWhenGroupsAreBalanced() {
        assertEquals("(", Parentheses.nextToken("(2+3)"))
    }

    @Test fun closesNestedGroupInnermostFirst() {
        assertEquals(")", Parentheses.nextToken("2(3+(4)"))
        assertEquals(")", Parentheses.nextToken("((2)"))
    }
}
