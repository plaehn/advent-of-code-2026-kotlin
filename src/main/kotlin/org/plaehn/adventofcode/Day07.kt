package org.plaehn.adventofcode

import org.plaehn.adventofcode.common.Coord

class Day07(
    private val input: List<String>
) {

    private sealed class LocationInstruction {
        abstract val location: String
    }

    private data class Absolute(override val location: String, val position: Coord) : LocationInstruction()
    private data class Relative(override val location: String, val delta: Coord, val relativeTo: String) : LocationInstruction()
    private data class Between(override val location: String, val lhs: String, val rhs: String) : LocationInstruction()

    private val instructions = input.map { line ->
        val tokens = line.split(" ")
        val location = tokens.first().trim()
        when (tokens[2]) {
            "at" -> Absolute(location, Coord.fromString(tokens[3]))
            "between" -> Between(location, tokens[3], tokens[5])
            else -> Relative(location, Coord.fromString(tokens[2]), tokens[4])
        }
    }.associateBy { it.location }

    fun solvePart1(): Int {
        return 0
    }

    fun solvePart2(): Int = 0
}
