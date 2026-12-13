package org.plaehn.adventofcode

import org.plaehn.adventofcode.Day09.Tile.DAMAGED
import org.plaehn.adventofcode.Day09.Tile.OBSTRUCTION
import org.plaehn.adventofcode.common.Coord
import org.plaehn.adventofcode.common.Coord.Companion.DOWN
import org.plaehn.adventofcode.common.Coord.Companion.LEFT
import org.plaehn.adventofcode.common.Coord.Companion.RIGHT
import org.plaehn.adventofcode.common.Coord.Companion.UP
import org.plaehn.adventofcode.common.Matrix


class Day09(
    input: List<String>
) {

    private enum class Tile(
        private val chr: Char,
        val connectsTo: Set<Coord>
    ) {
        OBSTRUCTION('#', setOf()),
        DAMAGED('.', setOf(LEFT, RIGHT, DOWN, UP)),
        VERTICAL('|', setOf(DOWN, UP)),
        HORIZONTAL('-', setOf(LEFT, RIGHT)),
        RIGHT_BOTTOM('F', setOf(DOWN, RIGHT)),
        LEFT_BOTTOM('7', setOf(DOWN, LEFT)),
        RIGHT_TOP('L', setOf(UP, RIGHT)),
        LEFT_TOP('J', setOf(UP, LEFT));

        fun connectsTo(direction: Coord): Boolean =
            connectsTo.contains(direction)

        override fun toString(): String = chr.toString()

        companion object {
            private val chr2Tile = entries.associateBy { it.chr }

            fun fromInput(chr: Char): Tile = chr2Tile[chr] ?: error("Invalid tile $chr")
        }
    }

    private val grid = Matrix.fromRows(
        rows = input.map { line -> line.toCharArray().toList().map { Tile.fromInput(it) } },
        defaultValue = OBSTRUCTION
    )

    fun solvePart1(): Int {
        println(grid)
        println()
        var lastHash: Int
        do {
            lastHash = grid.hashCode()
            (0..<grid.height()).forEach { row ->
                (0..<grid.width()).forEach { col ->
                    val current = Coord(col, row)
                    if (grid.get(current) == DAMAGED) {
                        val match = findMatchingTile(current)
                        grid[row][col] = match
                    }
                }
            }
            println(grid)
            println()
        } while (grid.hashCode() != lastHash)
        println("Result")
        println("------")
        println()
        println(grid)
        return 0
    }

    private fun findMatchingTile(current: Coord): Tile {
        val connectableNeighbors = grid.neighbors(current)
            .filter { neighbor -> grid[neighbor].connectsTo(current - neighbor) }
        val potentialMatch = connectableNeighbors.size == 2
                || connectableNeighbors.filterNot { grid.get(it) == DAMAGED }.size == 2
        val connectableNeighborCoords = if (connectableNeighbors.size == 2) {
            connectableNeighbors.map { neighbor -> neighbor - current }
        } else {
            connectableNeighbors.filterNot { grid.get(it) == DAMAGED }.map { neighbor -> neighbor - current }
        }
        val newTile = if (potentialMatch) {
            val match = Tile.entries
                .filterNot { it == DAMAGED || it == OBSTRUCTION }
                .firstOrNull { it.connectsTo.containsAll(connectableNeighborCoords) }
            match ?: DAMAGED
        } else {
            DAMAGED
        }
        return newTile
    }

    fun solvePart2(): Int = 0
}
