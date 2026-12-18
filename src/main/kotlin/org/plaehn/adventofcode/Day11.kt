package org.plaehn.adventofcode

import org.plaehn.adventofcode.Day11.Instruction.ConditionType.*
import org.plaehn.adventofcode.common.tokenize


class Day11(
    input: List<String>
) {

    private data class Instruction(
        val isAdd: Boolean,
        val x: Long,
        val conditionType: ConditionType,
        val conditionValue: Long
    ) {
        enum class ConditionType {
            LESS_THAN,
            GREATER_THAN,
            NONE
        }

        fun apply(acc: Long): Long {
            val applies = when (conditionType) {
                LESS_THAN -> acc < conditionValue
                GREATER_THAN -> acc > conditionValue
                NONE -> true
            }
            return if (!applies) {
                acc
            } else {
                if (isAdd) acc + x else x - acc
            }
        }
    }

    private val instructions = input.map {
        val tokens = it.tokenize()
        val isAdd = tokens[2] == "acc"
        val x = tokens[if (isAdd) 4 else 2].toLong()
        val isConditional = tokens.size > 5
        val conditionalType = when {
            isConditional && tokens[7] == "<" -> LESS_THAN
            isConditional && tokens[7] == ">" -> GREATER_THAN
            else -> NONE
        }
        val conditionalValue = if (isConditional) tokens[8].toLong() else 0
        Instruction(isAdd, x, conditionalType, conditionalValue)
    }

    fun solvePart1(): Long =
        instructions.fold(2026L) { acc, instruction ->
            instruction.apply(acc)
        }

    fun solvePart2(): Int = 0
}


