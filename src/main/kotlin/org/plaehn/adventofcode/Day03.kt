package org.plaehn.adventofcode

import org.plaehn.adventofcode.common.Coord
import org.plaehn.adventofcode.common.Matrix
import kotlin.math.max

class Day03(
    input: List<String>
) {

    private val grid = Matrix.fromRows(
        rows = input.map { line -> line.toCharArray().toList() },
        defaultValue = '.'
    )

    fun solvePart1(): Int =
        grid.findAll('#').flatMap { upperLeft ->
            (1..computeMaxDim()).mapNotNull { dim ->
                if (isSquare(upperLeft, dim)) {
                    upperLeft to dim
                } else {
                    null
                }
            }
        }.size

    fun solvePart2(): Int =
        grid.findAll('#').flatMap { upperLeft ->
            (1..computeMaxDim()).flatMap { dim ->
                (0..<dim).mapNotNull { rotation ->
                    if (isSquare(upperLeft, dim, rotation)) {
                        Triple(upperLeft, dim, rotation)
                    } else {
                        null
                    }
                }
            }
        }.size

    private fun computeMaxDim(): Int =
        max(grid.width(), grid.height())

    // always substract one rotation from x to account for upperLeft's rotation
    private fun isSquare(upperLeft: Coord, dim: Int, rotation: Int = 0): Boolean =
        isTree(upperLeft.y + rotation, upperLeft.x + dim - rotation)
                && isTree(upperLeft.y + dim, upperLeft.x + dim - 2 * rotation)
                && isTree(upperLeft.y + dim - rotation, upperLeft.x - rotation)

    private fun isTree(y: Int, x: Int): Boolean =
        grid.isInsideBounds(Coord(x, y)) && grid[y][x] == '#'
}
