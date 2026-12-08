package org.plaehn.adventofcode

import com.google.common.graph.GraphBuilder
import com.google.common.graph.MutableGraph
import org.plaehn.adventofcode.common.Matrix
import kotlin.math.sqrt

class Day06(
    private val input: List<String>
) {

    fun solvePart1(): Int {
        val graph = input.toUndirectedMutableGraph()
        do {
            val outerNodes = graph.nodes().filter { graph.degree(it) < 4 }
            outerNodes.forEach { node -> graph.removeNode(node) }
        } while (graph.nodes().size > 1)
        return graph.nodes().first()
    }

    fun solvePart2(): Int {
        val grid = createGrid()

        println(grid.toString(" "))

        return 0 // TODO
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
