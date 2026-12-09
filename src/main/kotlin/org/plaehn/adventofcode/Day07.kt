package org.plaehn.adventofcode

import com.google.common.collect.ArrayListMultimap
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
    private data class Extend(override val location: String, val lhs: String, val rhs: String) : LocationInstruction()

    private val instructions = input.map { line ->
        val tokens = line.split(" ")
        val location = tokens.first().trim()
        when (tokens[2]) {
            "at" -> Absolute(location, Coord.fromString(tokens[3]))
            "between" -> Between(location, tokens[3], tokens[5])
            else -> Relative(location, Coord.fromString(tokens[2]), tokens[4])
        }
    }

    private val forwardLocation2Instruction = ArrayListMultimap.create<String, LocationInstruction>().apply {
        instructions.forEach { put(it.location, it) }
    }

    private val mirrorInstructions = ArrayListMultimap.create<LocationInstruction, LocationInstruction>().apply {}

    private val backwardLocation2Instruction = ArrayListMultimap.create<String, LocationInstruction>().apply {
        instructions.flatMap { instruction ->
            when (instruction) {
                is Relative -> listOf(
                    Relative(instruction.relativeTo, instruction.delta * Coord(-1, -1), instruction.location).apply {
                        mirrorInstructions.put(this, instruction)
                        mirrorInstructions.put(instruction, this)
                    }
                )

                is Between -> listOf(
                    Extend(instruction.lhs, instruction.rhs, instruction.location).apply {
                        mirrorInstructions.put(this, instruction)
                        mirrorInstructions.put(instruction, this)
                    },
                    Extend(instruction.rhs, instruction.lhs, instruction.location).apply {
                        mirrorInstructions.put(this, instruction)
                        mirrorInstructions.put(instruction, this)
                    }
                )

                else -> emptyList()
            }
        }.forEach { put(it.location, it) }
    }

    fun solvePart1(): Coord = getPositionFor("SHOVEL")!!

    // This approach does not work. What we need to do instead is to treat the instructions
    // as a set of linear equations and use a tool like Microsoft Z3 to solve it
    fun solvePart2(): Coord = getPositionFor("X")!!

    private fun getPositionFor(location: String, seen: Set<LocationInstruction> = emptySet()): Coord? {
        val instructions = (forwardLocation2Instruction.get(location) + backwardLocation2Instruction.get(location))
            .filterNot { it in seen }
        if (instructions.isEmpty()) return null
        return instructions.firstNotNullOfOrNull { instruction ->
            val newSeen = seen + instruction + mirrorInstructions.get(instruction)
            when (instruction) {
                is Absolute -> instruction.position
                is Relative -> getPositionFor(instruction.relativeTo, newSeen)?.plus(instruction.delta)
                is Between -> {
                    val lhs = getPositionFor(instruction.lhs, newSeen)
                    val rhs = getPositionFor(instruction.rhs, newSeen)
                    if (lhs == null || rhs == null) null else (lhs + rhs) / 2
                }

                is Extend -> {
                    val lhs = getPositionFor(instruction.rhs, newSeen)
                    val rhs = getPositionFor(instruction.lhs, newSeen)
                    if (lhs == null || rhs == null) null else (rhs - lhs) * 2 + lhs
                }
            }
        }
    }
}
