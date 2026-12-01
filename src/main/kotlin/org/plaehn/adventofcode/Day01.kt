package org.plaehn.adventofcode

import org.plaehn.adventofcode.common.product

class Day01(
    private val input: List<String>
) {

    fun solvePart1(): Int = solve(compareByDescending { it.value })

    fun solvePart2(): Int = solve(compareBy { it.value })

    private fun solve(comparator: Comparator<Map.Entry<Int, Int>>): Int =
        input
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedWith(comparator)
            .take(3)
            .map { it.key }
            .product()
}
