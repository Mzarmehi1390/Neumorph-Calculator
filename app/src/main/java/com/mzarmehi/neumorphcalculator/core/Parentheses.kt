package com.mzarmehi.neumorphcalculator.core

/**
 * Chooses the next parenthesis for the single "()" key on the keypad so that
 * repeated taps alternate between opening and closing groups.
 */
object Parentheses {
    fun nextToken(expression: String): String {
        if (expression.isEmpty()) return "("
        val open = expression.count { it == '(' }
        val close = expression.count { it == ')' }
        val last = expression.last()
        val canClose = last.isDigit() || last == ')' || last == '%' || last == 'π'
        return if (open > close && canClose) ")" else "("
    }
}
