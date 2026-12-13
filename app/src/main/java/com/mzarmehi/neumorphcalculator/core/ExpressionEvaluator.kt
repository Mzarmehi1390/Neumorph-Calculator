package com.mzarmehi.neumorphcalculator.core
import kotlin.math.*
class ExpressionEvaluator {
    fun evaluate(source: String, degrees: Boolean = true): Double {
        val normalized = source.replace("×", "*").replace("÷", "/").replace("−", "-")
        val parser = Parser(normalized, degrees)
        val result = parser.expression()
        parser.expectEnd()
        if (!result.isFinite()) throw ArithmeticException("نتیجه خارج از محدوده است")
        return if (abs(result) < 1e-12) 0.0 else result
    }
    private class Parser(private val input: String, private val degrees: Boolean) {
        private var i = 0
        fun expression(): Double {
            var v = term()
            while (true) { skip(); v = when { take('+') -> v + term(); take('-') -> v - term(); else -> return v } }
        }
        private fun term(): Double {
            var v = power()
            while (true) { skip(); v = when {
                take('*') -> v * power()
                take('/') -> { val d = power(); if (d == 0.0) throw ArithmeticException("تقسیم بر صفر مجاز نیست"); v / d }
                else -> return v
            } }
        }
        private fun power(): Double { var v = unary(); skip(); if (take('^')) v = v.pow(power()); return v }
        private fun unary(): Double { skip(); if (take('+')) return unary(); if (take('-')) return -unary(); return postfix() }
        private fun postfix(): Double { var v = primary(); skip(); while (take('%')) v /= 100.0; return v }
        private fun primary(): Double {
            skip()
            if (take('(')) { val v = expression(); skip(); if (!take(')')) fail("پرانتز بسته نشده است"); return v }
            if (i < input.length && (input[i].isDigit() || input[i] == '.')) return number()
            val name = identifier()
            if (name.isEmpty()) fail("عبارت نامعتبر است")
            if (name == "pi") return Math.PI
            if (name == "e") return Math.E
            skip(); if (!take('(')) fail("بعد از تابع باید پرانتز بیاید")
            val a = expression(); skip(); if (!take(')')) fail("پرانتز بسته نشده است")
            val rad = if (degrees) Math.toRadians(a) else a
            return when (name) {
                "sin" -> sin(rad); "cos" -> cos(rad); "tan" -> tan(rad)
                "asin" -> angle(asin(a)); "acos" -> angle(acos(a)); "atan" -> angle(atan(a))
                "sqrt" -> sqrt(a); "ln" -> ln(a); "log" -> log10(a); "abs" -> abs(a)
                "floor" -> floor(a); "ceil" -> ceil(a); "round" -> round(a)
                else -> fail("تابع ناشناخته: $name")
            }
        }
        private fun angle(v: Double) = if (degrees) Math.toDegrees(v) else v
        private fun number(): Double {
            val start = i; var dots = 0
            while (i < input.length && (input[i].isDigit() || input[i] == '.')) { if (input[i] == '.') dots++; if (dots > 1) fail("عدد نامعتبر است"); i++ }
            return input.substring(start, i).toDoubleOrNull() ?: fail("عدد نامعتبر است")
        }
        private fun identifier(): String { val s = i; while (i < input.length && input[i].isLetter()) i++; return input.substring(s, i).lowercase() }
        fun expectEnd() { skip(); if (i != input.length) fail("بخش اضافی در عبارت وجود دارد") }
        private fun skip() { while (i < input.length && input[i].isWhitespace()) i++ }
        private fun take(c: Char): Boolean { if (i < input.length && input[i] == c) { i++; return true }; return false }
        private fun fail(message: String): Nothing = throw IllegalArgumentException(message)
    }
}
