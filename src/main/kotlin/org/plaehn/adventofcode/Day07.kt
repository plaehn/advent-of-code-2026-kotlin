package org.plaehn.adventofcode

import org.plaehn.adventofcode.common.Coord

class Day07(
    input: List<String>
) {

    private sealed class LocationInstruction {
        abstract val location: String
    }

    private data class Absolute(override val location: String, val position: Coord) : LocationInstruction()
    private data class Relative(override val location: String, val delta: Coord, val relativeTo: String) : LocationInstruction()
    private data class Between(override val location: String, val lhs: String, val rhs: String) : LocationInstruction()

    private val location2Instruction = input.map { line ->
        val tokens = line.split(" ")
        val location = tokens.first().trim()
        when (tokens[2]) {
            "at" -> Absolute(location, Coord.fromString(tokens[3]))
            "between" -> Between(location, tokens[3], tokens[5])
            else -> Relative(location, Coord.fromString(tokens[2]), tokens[4])
        }
    }.associateBy { it.location }

    fun solvePart1(): Coord = getPositionFor("SHOVEL")

    private fun getPositionFor(location: String): Coord =
        when (val instruction = location2Instruction.getValue(location)) {
            is Absolute -> instruction.position
            is Relative -> getPositionFor(instruction.relativeTo) + instruction.delta
            is Between -> (getPositionFor(instruction.lhs) + getPositionFor(instruction.rhs)) / 2
        }

    fun solvePart2(): Int = 0
}
