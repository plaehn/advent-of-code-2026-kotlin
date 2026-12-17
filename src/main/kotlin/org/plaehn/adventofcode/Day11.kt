package org.plaehn.adventofcode

import org.plaehn.adventofcode.Day11.Instruction.InstructionType.ADD
import org.plaehn.adventofcode.Day11.Instruction.InstructionType.SUBTRACT
import org.plaehn.adventofcode.common.tokenize


class Day11(
    input: List<String>
) {

    private data class Instruction(
        val type: InstructionType,
        val x: Long,
        val condition: (Long) -> Boolean
    ) {
        fun apply(acc: Long): Long =
            if (condition(acc)) {
                if (type == ADD) {
                    acc + x
                } else {
                    x - acc
                }
            } else {
                acc
            }

        enum class InstructionType {
            ADD, SUBTRACT
        }
    }

    private val instructions = input.map {
        val tokens = it.tokenize()
        val type = if (tokens[2] == "acc") ADD else SUBTRACT
        val x = tokens[if (type == ADD) 4 else 2].toLong()
        val condition = when {
            tokens.size > 5 -> {
                val amount = tokens[8].toLong()
                if (tokens[7] == "<") {
                    fun(acc: Long): Boolean { return acc < amount }
                } else {
                    fun(acc: Long): Boolean { return acc > amount }
                }
            }

            else -> {
                fun(acc: Long): Boolean { return true }
            }
        }
        Instruction(type, x, condition)
    }

    fun solvePart1(): Long =
        instructions.fold(2026L) { acc, instruction ->
            instruction.apply(acc)
        }

    fun solvePart2(): Int = 0
}


