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

        fun propagateBackwards(range: LongRange): List<LongRange> {
            val prev = if (isAdd) {
                (range.first - x)..(range.last - x)
            } else {
                (x - range.last)..(x - range.first)
            }

            val noopRange = when (conditionType) {
                GREATER_THAN -> Long.MIN_VALUE..conditionValue
                LESS_THAN -> conditionValue..Long.MAX_VALUE
                NONE -> Long.MAX_VALUE..Long.MIN_VALUE
            }

            val applyRange = when (conditionType) {
                GREATER_THAN -> conditionValue.inc()..Long.MAX_VALUE
                LESS_THAN -> Long.MIN_VALUE..conditionValue.dec()
                NONE -> Long.MIN_VALUE..Long.MAX_VALUE
            }

            return listOf(prev intersectWith applyRange, range intersectWith noopRange)
        }

        private infix fun LongRange.intersectWith(other: LongRange): LongRange =
            maxOf(this.first, other.first)..minOf(this.last, other.last)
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

    fun Iterable<LongRange>.removeOverlaps(): List<LongRange> = buildList {
        val ranges = this@removeOverlaps
            .filterNot(LongRange::isEmpty)
            .sortedBy(LongRange::first)
        add(ranges.firstOrNull() ?: return@buildList)

        for (range in ranges) {
            val last = last()
            if (last.last >= range.first - 1) {
                this[lastIndex] = last.first..maxOf(last.last, range.last)
            } else {
                addLast(range)
            }
        }
    }

    fun solvePart1(): Long =
        instructions.fold(2026L) { acc, instruction ->
            instruction.apply(acc)
        }

    fun solvePart2(): Long =
        instructions
            .asReversed()
            .fold(listOf(2026L..2026L)) { acc, instruction ->
                acc
                    .flatMap(instruction::propagateBackwards)
                    .removeOverlaps()
            }
            .sumOf { it.last - it.first + 1 }
}


