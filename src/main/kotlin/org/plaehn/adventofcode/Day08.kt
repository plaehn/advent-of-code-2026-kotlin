package org.plaehn.adventofcode

import kotlin.math.ceil
import kotlin.math.sqrt


class Day08(
    input: List<String>
) {

    private val seed: String
    private val start: Int
    private val length: Int

    init {
        input.map { it.split(": ")[1] }.apply {
            seed = this[0]
            start = this[1].toInt()
            length = this[2].toInt()
        }
    }

    fun solvePart1(): String = solve(start.toLong())

    fun solvePart2(): String = solve(start + 100000000000000)

    private fun solve(start: Long): String =
        (start..<start + length).map { idx ->
            findCharacterAt(idx)
        }.joinToString("")

    private fun findCharacterAt(idx: Long): Char {
        var current = idx
        while (current > seed.length) {
            val targetLength = current - seed.length
            val (n, t) = findSmallestTriangularNumberGreaterThanOrEqualTo(targetLength)
            val length = t + seed.length
            current = n + length - current
        }
        return seed[current.toInt() - 1]
    }

    private fun findSmallestTriangularNumberGreaterThanOrEqualTo(targetLength: Long): Pair<Long, Long> {
        var n = ceil(sqrt(targetLength * 2.0)).toLong()
        var t = n * (n + 1) / 2
        while (t >= targetLength) {
            val newT = n * (n - 1) / 2
            if (newT < targetLength) break
            n--
            t = newT
        }
        return n to t
    }
}
