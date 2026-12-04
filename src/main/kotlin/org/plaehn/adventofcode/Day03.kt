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

    fun solvePart1(): Int = solve(maxRotation = 0)

    fun solvePart2(): Int = solve(maxRotation = grid.width())

    private fun solve(maxRotation: Int): Int =
        grid.findAll('#').sumOf { upperLeft ->
            (1..grid.width()).sumOf { dim ->
                (0..<min(dim, maxRotation + 1)).count { rotation ->
                    isSquare(upperLeft, dim, rotation)
                }
            }
        }

    // always substract one rotation from x to account for upperLeft's rotation
    private fun isSquare(upperLeft: Coord, dim: Int, rotation: Int = 0): Boolean =
        isTree(upperLeft.y + rotation, upperLeft.x + dim - rotation)
                && isTree(upperLeft.y + dim, upperLeft.x + dim - 2 * rotation)
                && isTree(upperLeft.y + dim - rotation, upperLeft.x - rotation)

    private fun isTree(y: Int, x: Int): Boolean =
        grid.isInsideBounds(Coord(x, y)) && grid[y][x] == '#'
}
