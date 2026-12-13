package com.mzarmehi.neumorphcalculator.core

import kotlin.math.*

class ExpressionEvaluator {
    fun evaluate(source: String, degrees: Boolean = true): Double {
        val normalized = normalizeInput(source)
            .replace("×", "*")
            .replace("÷", "/")
            .replace("−", "-")
        val parser = Parser(normalized, degrees)
        val result = parser.expression()
        parser.expectEnd()
        if (!result.isFinite()) throw ArithmeticException("Result is out of range")
        return if (result == 0.0) 0.0 else result
    }

    private fun normalizeInput(source: String): String = buildString(source.length) {
        source.forEach { character ->
            when (character) {
                in '۰'..'۹' -> append(('0'.code + (character - '۰')).toChar())
                in '٠'..'٩' -> append(('0'.code + (character - '٠')).toChar())
                '٫' -> append('.')
                '٬', '،' -> Unit
                else -> append(character)
            }
        }
    }

    private class Parser(private val input: String, private val degrees: Boolean) {
        private var i = 0

        fun expression(): Double {
            var value = term()
            while (true) {
                skip()
                value = when {
                    take('+') -> value + term()
                    take('-') -> value - term()
                    else -> return value
                }
            }
        }

        private fun term(): Double {
            var value = unary()
            while (true) {
                skip()
                value = when {
                    take('*') -> value * unary()
                    take('/') -> {
                        val divisor = unary()
                        if (divisor == 0.0) throw ArithmeticException("Division by zero")
                        value / divisor
                    }
                    startsImplicitFactor() -> value * unary()
                    else -> return value
                }
            }
        }

        // Unary signs have lower precedence than exponentiation, while exponents
        // remain right-associative and may themselves be negative.
        private fun unary(): Double {
            skip()
            if (take('+')) return unary()
            if (take('-')) return -unary()
            return power()
        }

        private fun power(): Double {
            var value = postfix()
            skip()
            if (take('^')) value = value.pow(unary())
            return value
        }

        private fun postfix(): Double {
            var value = primary()
            skip()
            while (take('%')) value /= 100.0
            return value
        }

        private fun primary(): Double {
            skip()
            if (take('(')) {
                val value = expression()
                skip()
                if (!take(')')) fail("Missing closing parenthesis")
                return value
            }
            if (i < input.length && (input[i].isDigit() || input[i] == '.')) return number()

            val name = identifier()
            if (name.isEmpty()) fail("Invalid expression")
            if (name == "pi") return Math.PI
            if (name == "e") return Math.E

            skip()
            if (!take('(')) fail("Expected an opening parenthesis after function")
            val argument = expression()
            skip()
            if (!take(')')) fail("Missing closing parenthesis")

            val radians = if (degrees) Math.toRadians(argument) else argument
            return when (name) {
                "sin" -> sin(radians)
                "cos" -> cos(radians)
                "tan" -> tangent(radians)
                "asin" -> angle(asin(argument))
                "acos" -> angle(acos(argument))
                "atan" -> angle(atan(argument))
                "sqrt" -> sqrt(argument)
                "ln" -> ln(argument)
                "log" -> log10(argument)
                "abs" -> abs(argument)
                "floor" -> floor(argument)
                "ceil" -> ceil(argument)
                "round" -> round(argument)
                else -> fail("Unknown function: $name")
            }
        }

        private fun tangent(radians: Double): Double {
            val cosine = cos(radians)
            if (abs(cosine) < 1e-12) {
                throw ArithmeticException("Tangent is undefined at this angle")
            }
            return sin(radians) / cosine
        }

        private fun startsImplicitFactor(): Boolean {
            if (i >= input.length) return false
            val next = input[i]
            return next == '(' || next.isLetter()
        }

        private fun angle(value: Double) = if (degrees) Math.toDegrees(value) else value

        private fun number(): Double {
            val start = i
            var dots = 0
            while (i < input.length && (input[i].isDigit() || input[i] == '.')) {
                if (input[i] == '.') dots++
                if (dots > 1) fail("Invalid number")
                i++
            }

            // Consume scientific notation only when at least one exponent digit
            // follows, preserving implicit multiplication by Euler's constant: 2e.
            if (i < input.length && (input[i] == 'e' || input[i] == 'E')) {
                val marker = i
                var exponentIndex = i + 1
                if (exponentIndex < input.length &&
                    (input[exponentIndex] == '+' || input[exponentIndex] == '-')
                ) {
                    exponentIndex++
                }
                val exponentDigitsStart = exponentIndex
                while (exponentIndex < input.length && input[exponentIndex].isDigit()) {
                    exponentIndex++
                }
                i = if (exponentIndex > exponentDigitsStart) exponentIndex else marker
            }

            return input.substring(start, i).toDoubleOrNull() ?: fail("Invalid number")
        }

        private fun identifier(): String {
            val start = i
            while (i < input.length && input[i].isLetter()) i++
            return input.substring(start, i).lowercase()
        }

        fun expectEnd() {
            skip()
            if (i != input.length) fail("Unexpected trailing input")
        }

        private fun skip() {
            while (i < input.length && input[i].isWhitespace()) i++
        }

        private fun take(char: Char): Boolean {
            if (i < input.length && input[i] == char) {
                i++
                return true
            }
            return false
        }

        private fun fail(message: String): Nothing = throw IllegalArgumentException(message)
    }
}
