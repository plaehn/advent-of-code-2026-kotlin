package org.plaehn.adventofcode

class Day05(
    input: String
) {

    private sealed interface Button {
        fun press(displayValue: Int): Int
    }

    private class Append(val a: Int) : Button {
        override fun press(displayValue: Int): Int = (displayValue.toString() + a.toString()).toInt()
        override fun toString(): String = "[$a]"
    }

    private class Multiply(val a: Int) : Button {
        override fun press(displayValue: Int): Int = displayValue * a
        override fun toString(): String = "[*$a]"
    }

    private class Divide(val a: Int) : Button {
        override fun press(displayValue: Int): Int = displayValue / a
        override fun toString(): String = "[/$a]"
    }

    private class Replace(val a: Int, val b: Int) : Button {
        override fun press(displayValue: Int): Int =
            displayValue.toString().replace(a.digitToChar(), b.digitToChar()).toInt()

        override fun toString(): String = "[$a->$b]"
    }

    private class ToOctal : Button {
        override fun press(displayValue: Int): Int = Integer.toString(displayValue, 8).toInt()
        override fun toString(): String = "[oct]"
    }

    private class Backspace : Button {
        override fun press(displayValue: Int): Int = displayValue / 10
        override fun toString(): String = "[bksp]"
    }

    private val buttons = input
        .split(' ')
        .map { it.drop(1).dropLast(1) }
        .map {
            when {
                it.first() == '*' -> Multiply(it.drop(1).toInt())
                it.first() == '/' -> Divide(it.drop(1).toInt())
                it.contains("->") -> Replace(it.take(1).toInt(), it.takeLast(1).toInt())
                it == "oct" -> ToOctal()
                it == "bksp" -> Backspace()
                else -> Append(it.toInt())
            }
        }.toSet()

    fun solvePart1(): Int {

        val initialValues = buttons.map { it.press(0) }.toSet()

        val secondRoundValues = initialValues.flatMap { value ->
            buttons.map { button ->
                button.press(value)
            }
        }.toSet().sorted()

        val thirdRoundValues = secondRoundValues.flatMap { value ->
            buttons.map { button ->
                button.press(value)
            }
        }.toSet().sorted()


        return thirdRoundValues.sum()
    }

    fun solvePart2(): Int = 0
}
