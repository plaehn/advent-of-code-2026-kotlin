package org.plaehn.adventofcode

import org.plaehn.adventofcode.common.Coord
import org.plaehn.adventofcode.common.Coord.Companion.DIRECTIONS
import org.plaehn.adventofcode.common.Matrix
import org.plaehn.adventofcode.common.chunkByBlankLines
import org.plaehn.adventofcode.common.product


class Day10(
    input: String
) {

    private val regions = input.chunkByBlankLines()


    fun solvePart1(): Long =
        regions.map { region ->
            region.toPartitions().sumOf { partition ->
                partition.toGrid().findShortestPathLength()
            }
        }.product()

    private fun List<String>.toPartitions(): List<List<String>> {
        val robots = this[1].count { it == '@' }
        val width = first().length / robots
        return (0..<robots).map { idx ->
            map { row ->
                row.substring(idx * width, (1 + idx) * width + 1)
            }
        }
    }

    private fun List<String>.toGrid(): Matrix<Char> =
        Matrix.fromRows(
            rows = map { row -> row.toCharArray().toList() },
            defaultValue = '.'
        )

    private fun Matrix<Char>.findShortestPathLength(): Long {
        data class State(
            val current: Coord,
            val seen: Set<Coord>,
            val pathLength: Int
        )

        fun find(state: State): Int =
            if (this[state.current] == 'S') {
                state.pathLength
            } else {
                neighbors(state.current)
                    .filter { this[it] != '#' }
                    .filter { it !in state.seen }
                    .minOfOrNull { neighbor ->
                        find(
                            State(
                                current = neighbor,
                                seen = state.seen + state.current,
                                pathLength = state.pathLength + 1
                            )
                        )
                    }
                    ?: Int.MAX_VALUE
            }

        return find(State(current = Coord(1, 1), seen = setOf(Coord(1, 1)), pathLength = 0)).toLong()
    }

    fun solvePart2(): Long =
        regions.map { region ->
            val grid = region.toGrid()
            val pathLength = grid.findMinimumInstructionCount()
            printlnIfEnabled("Path length: $pathLength")
            printlnIfEnabled("")
            pathLength
        }.product()

    private fun Matrix<Char>.findMinimumInstructionCount(): Long {
        data class State(
            val currentPositions: List<Coord>,
            val seen: List<Set<Coord>>,
            val instructionCount: Int
        )

        fun areAllInShelter(state: State) =
            state.currentPositions.filterIndexed { index, coord ->
                val inShelter = this[coord] == 'S'
                //if (inShelter) printlnIfEnabled("Robot $index in shelter at instruction ${state.instructionCount}")
                inShelter
            }.size == state.currentPositions.size

        fun areAllOnSeenPositions(state: State): Boolean =
            state.currentPositions.filterIndexed { index, coord ->
                coord in state.seen[index]
            }.size == state.currentPositions.size

        fun advanceIfPossible(position: Coord, direction: Coord) =
            if (this[position + direction] != '#') position + direction else position


        fun find(state: State): Int? {
            printlnIfEnabled(state.toString())
            printlnIfEnabled("")
            val grid: Matrix<Char> = this.copy()
            grid.findAll('@').forEach { grid[it] = '.' }
            state.currentPositions.forEach { grid[it] = '@' }
            printlnIfEnabled("Round ${state.instructionCount}")
            printlnIfEnabled(grid.toString())
            printlnIfEnabled("")

            return if (areAllInShelter(state)) {
                printlnIfEnabled("Final state with count: ${state.instructionCount}")
                state.instructionCount
            } else if (areAllOnSeenPositions(state)) {
                printlnIfEnabled("All already seen, backtracking")
                null
            } else {
                val results = DIRECTIONS
                    .map { direction ->
                        printlnIfEnabled("Direction: $direction")
                        find(
                            State(
                                currentPositions = state.currentPositions.map { advanceIfPossible(it, direction) },
                                seen = state.seen.zip(state.currentPositions).map { (seen, current) -> seen + current },
                                instructionCount = state.instructionCount + 1
                            )
                        )
                    }
                    .filterNotNull()
                if (results.isEmpty()) {
                    null
                } else {
                    results.minOf { it }
                }
            }
        }

        val robots = findAll('@')
        return find(State(currentPositions = robots.toList(), List(robots.size) { emptySet() }, instructionCount = 0))
            ?.toLong()
            ?: error("Found no path")
    }


    private val enablePrint = false

    private fun printlnIfEnabled(string: String) {
        if (enablePrint) println(string)
    }
}


