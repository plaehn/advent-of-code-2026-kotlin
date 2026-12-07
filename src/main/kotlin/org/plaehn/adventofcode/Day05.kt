package org.plaehn.adventofcode

import kotlin.math.min

class Day05(
    input: String
) {

    private sealed interface Button {
        fun press(displayValue: Int): Int
    }

    private class Append(val a: Int) : Button {
        override fun press(displayValue: Int): Int = (displayValue.toString() + a.toString()).toInt()
    }

    private class Multiply(val a: Int) : Button {
        override fun press(displayValue: Int): Int = displayValue * a
    }

    private class Divide(val a: Int) : Button {
        override fun press(displayValue: Int): Int = displayValue / a
    }

    private class Replace(val a: Int, val b: Int) : Button {
        override fun press(displayValue: Int): Int =
            displayValue.toString().replace(a.digitToChar(), b.digitToChar()).toInt()
    }

    private class ToOctal : Button {
        override fun press(displayValue: Int): Int = Integer.toString(displayValue, 8).toInt()
    }

    private class Backspace : Button {
        override fun press(displayValue: Int): Int = displayValue / 10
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

    private data class Run(
        val number: Int,
        val displayValues: Set<Int>
    )

    fun solvePart1(): Int = solve { run, _ -> run.number == 3 }

    fun solvePart2(): Int = solve { run, newDisplayValues -> run.displayValues == newDisplayValues }

    private fun solve(exitCondition: (Run, Set<Int>) -> Boolean): Int {
        var run = Run(0, setOf(0))

        do {
            val newDisplayValues = run.displayValues.flatMap { value ->
                buttons.map { button -> min(button.press(value), 9999) }
            }.toSet()

            if (exitCondition(run, newDisplayValues)) break

            run = Run(run.number + 1, run.displayValues + newDisplayValues)
        } while (true)

        return run.displayValues.sum()
    }
}
