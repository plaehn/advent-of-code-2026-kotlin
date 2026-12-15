package org.plaehn.adventofcode

import org.plaehn.adventofcode.common.Coord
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

    fun solvePart2(): Long = 0
}


