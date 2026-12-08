package org.plaehn.adventofcode

import com.google.common.graph.GraphBuilder
import com.google.common.graph.MutableGraph
import org.plaehn.adventofcode.common.Coord
import org.plaehn.adventofcode.common.Matrix
import kotlin.math.sqrt

class Day06(
    private val input: List<String>
) {

    fun solvePart1(): Int {
        val grid = createGrid()
        return grid[grid.width() / 2][grid.height() / 2]
    }

    fun solvePart2(
        fixedLights: Map<Int, Coord>,
        target: Int
    ): Coord {
        var grid = createGrid()
        repeat(4) {
            val targetCoord = findTargetCoordinate(fixedLights, grid, target)
            if (targetCoord != null) return targetCoord
            grid = grid.rotateRight()
        }
        grid = grid.flipHorizontally()
        repeat(4) {
            val targetCoord = findTargetCoordinate(fixedLights, grid, target)
            if (targetCoord != null) return targetCoord
            grid = grid.rotateRight()
        }
        throw IllegalStateException("Should not get here")
    }

    private fun findTargetCoordinate(
        fixedLights: Map<Int, Coord>,
        grid: Matrix<Int>,
        target: Int
    ): Coord? {
        val currentLightPositions = fixedLights.keys.map { grid.findAll(it).single() }
        val deltas =
            fixedLights.keys
                .map { fixedLights[it] }
                .zip(currentLightPositions)
                .map { (lhs, rhs) -> lhs!!.minus(rhs) }
                .toSet()
        if (deltas.size == 1) {
            val delta = deltas.single()
            val targetCoord = grid.findAll(target).single()
            return targetCoord + delta
        }
        return null
    }

    private fun createGrid(): Matrix<Int> {
        val graph = input.toUndirectedMutableGraph()
        val dimension = sqrt(graph.nodes().size.toDouble()).toInt()
        val grid = Matrix.fromDimensions(dimension, dimension, -1)
        val seen = mutableSetOf<Int>()

        // first row
        var col = 0
        var current = graph.nodes().filter { graph.degree(it) == 2 }.first()
        while (true) {
            grid[0][col++] = current
            seen.add(current)
            if (col % dimension == 0) break
            current = graph.adjacentNodes(current)
                .filter { graph.degree(it) < 4 }
                .filter { !seen.contains(it) }
                .first()
        }

        // remaining rows
        (1..<dimension).forEach { row ->
            (0..<dimension).forEach { col ->
                grid[row][col] = graph.adjacentNodes(grid[row - 1][col])
                    .filter { !seen.contains(it) }
                    .single()
                seen.add(grid[row][col])
            }
        }
        return grid
    }


    private fun List<String>.toUndirectedMutableGraph(): MutableGraph<Int> {
        val graph = GraphBuilder.undirected().allowsSelfLoops(false).build<Int>()
        this.forEach { line ->
            val (from, tos) = line.split("-")
            val fromNode = from.trim().toInt()
            tos.split(",").forEach { to ->
                val toNode = to.trim().toInt()
                graph.putEdge(fromNode, toNode)
            }
        }
        return graph
    }
}
