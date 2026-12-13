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
    private val input: List<String>
) {

    private enum class Tile(
        private val chr: Char,
        val connectsTo: Set<Coord>,
        val printTime: Int
    ) {
        OBSTRUCTION('#', setOf(), 0),
        DAMAGED('.', setOf(LEFT, RIGHT, DOWN, UP), 0),
        VERTICAL('|', setOf(DOWN, UP), 2),
        HORIZONTAL('-', setOf(LEFT, RIGHT), 3),
        RIGHT_BOTTOM('F', setOf(DOWN, RIGHT), 5),
        LEFT_BOTTOM('7', setOf(DOWN, LEFT), 7),
        RIGHT_TOP('L', setOf(UP, RIGHT), 11),
        LEFT_TOP('J', setOf(UP, LEFT), 13);

        fun connectsTo(direction: Coord): Boolean =
            connectsTo.contains(direction)

        override fun toString(): String = chr.toString()

        companion object {
            private val chr2Tile = entries.associateBy { it.chr }

            fun fromInput(chr: Char): Tile = chr2Tile[chr] ?: error("Invalid tile $chr")
        }
    }

    private fun computeGrid(input: List<String>): Matrix<Tile> = Matrix.fromRows(
        rows = input.map { line -> line.toCharArray().toList().map { Tile.fromInput(it) } },
        defaultValue = OBSTRUCTION
    )

    fun solvePart1(): Long =
        computeGrid(input).fixMainboard().computePrintingTime()

    private fun Matrix<Tile>.fixMainboard(): Matrix<Tile> {
        var lastHash: Int
        do {
            lastHash = this.hashCode()
            deduceTraces()
        } while (this.hashCode() != lastHash)
        return this
    }

    private fun Matrix<Tile>.deduceTraces() {
        toMap().forEach { (coord, tile) ->
            if (tile == DAMAGED) {
                val match = findMatchingTile(coord)
                this[coord] = match
            }
        }
    }

    private fun Matrix<Tile>.computePrintingTime(): Long =
        toMap().map { (coord, tile) ->
            (1 + coord.y + coord.x * 1000L) * tile.printTime
        }.sum()

    private fun Matrix<Tile>.findMatchingTile(current: Coord): Tile {
        val connectable = neighbors(current)
            .filter { neighbor -> this[neighbor].connectsTo(current - neighbor) }
        val matching = if (connectable.size == 2) {
            connectable
        } else {
            connectable.filterNot { get(it) == DAMAGED }
        }
        if (matching.size != 2) return DAMAGED

        val directions = matching.map { neighbor -> neighbor - current }
        return Tile.entries.firstOrNull {
            it != DAMAGED && it != OBSTRUCTION && it.connectsTo.containsAll(directions)
        } ?: DAMAGED
    }

    fun solvePart2(): Int {
        computeGrid(input).fixMainboard().findLoop().computePrintingTime()
        return 0
    }

    private fun Matrix<Tile>.findLoop(): Matrix<Tile> {
        return this
    }
}
