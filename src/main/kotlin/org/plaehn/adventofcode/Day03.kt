package org.plaehn.adventofcode

import org.plaehn.adventofcode.common.Coord
import org.plaehn.adventofcode.common.Matrix
import kotlin.math.min

class Day03(
    input: List<String>
) {

    private val grid = Matrix.fromRows(
        rows = input.map { line -> line.toCharArray().toList() },
        defaultValue = '.'
    )

    fun solvePart1(): Int =
        grid.findAll('#').flatMap { upperLeft ->
            (1..computeMaxDim(upperLeft)).mapNotNull { dim ->
                if (isSquare(upperLeft, dim)) {
                    upperLeft to dim
                } else {
                    null
                }
            }
        }.size

    private fun computeMaxDim(upperLeft: Coord): Int =
        min(grid.width() - upperLeft.x, grid.height() - upperLeft.y) - 1

    private fun isSquare(upperLeft: Coord, dim: Int): Boolean =
        grid[upperLeft.y + dim][upperLeft.x] == '#' &&
                grid[upperLeft.y][upperLeft.x + dim] == '#' &&
                grid[upperLeft.y + dim][upperLeft.x + dim] == '#'

    fun solvePart2(): Int = 0

}
