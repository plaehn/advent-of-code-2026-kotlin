package org.plaehn.adventofcode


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

    fun solvePart1(): String {
        var idx = 1
        var result = seed
        while (result.length < start + length) {
            result += result.drop(idx - 1).take(idx).reversed()
            ++idx
        }
        return result.substring(start - 1, start - 1 + length)
    }

    fun solvePart2(): String = ""
}
