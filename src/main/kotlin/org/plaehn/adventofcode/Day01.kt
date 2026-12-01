package org.plaehn.adventofcode

import org.plaehn.adventofcode.common.product

class Day01(
   private val input: List<String>
) {

    fun solvePart1(): Int =
        input
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .product()

    fun solvePart2(): Int = 0
}
