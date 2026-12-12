package org.plaehn.adventofcode

import org.plaehn.adventofcode.common.Matrix


class Day09(
    input: List<String>
) {

    private enum class Tile(private val chr: Char) {
        OBSTRUCTION('#'),
        DAMAGED('.'),
        VERTICAL('|'),
        HORIZONTAL('-'),
        RIGHT_BOTTOM('F'),
        LEFT_BOTTOM('7'),
        RIGHT_TOP('L'),
        LEFT_TOP('J');

        override fun toString(): String = chr.toString()

        companion object {
            private val chr2Tile = entries.associateBy { it.chr }

            fun fromInput(chr: Char): Tile = chr2Tile[chr] ?: error("Invalid tile $chr")
        }
    }

    private val grid = Matrix.fromRows(
        rows = input.map { line -> line.toCharArray().toList().map { Tile.fromInput(it) } },
        defaultValue = Tile.OBSTRUCTION
    )

    fun solvePart1(): Int {
        println(grid)
        return 0
    }

    fun solvePart2(): Int = 0
}
