package org.plaehn.adventofcode

import com.google.common.graph.GraphBuilder
import com.google.common.graph.MutableGraph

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

    fun solvePart2(): Int = 0
}
