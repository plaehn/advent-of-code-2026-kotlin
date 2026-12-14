package org.plaehn.adventofcode

import org.plaehn.adventofcode.Day09.Tile.DAMAGED
import org.plaehn.adventofcode.Day09.Tile.OBSTRUCTION
import org.plaehn.adventofcode.common.Coord
import org.plaehn.adventofcode.common.Coord.Companion.DOWN
import org.plaehn.adventofcode.common.Coord.Companion.LEFT
import org.plaehn.adventofcode.common.Coord.Companion.RIGHT
import org.plaehn.adventofcode.common.Coord.Companion.UP
import org.plaehn.adventofcode.common.Matrix
import java.util.*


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

        fun isCompatible(neighbor: Tile, directionToNeighbor: Coord): Boolean {
            val connectsToNeighbor = connectsTo.contains(directionToNeighbor)
            val neighborConnectsToThis = when (directionToNeighbor) {
                UP -> neighbor.connectsTo.contains(DOWN)
                DOWN -> neighbor.connectsTo.contains(UP)
                LEFT -> neighbor.connectsTo.contains(RIGHT)
                RIGHT -> neighbor.connectsTo.contains(LEFT)
                else -> error("Should not happen")
            }
            return (connectsToNeighbor && neighborConnectsToThis) || (!connectsToNeighbor && !neighborConnectsToThis)
        }

        fun connectsBothWays(neighbor: Tile, directionToNeighbor: Coord): Boolean {
            val connectsToNeighbor = connectsTo.contains(directionToNeighbor)
            val neighborConnectsToThis = when (directionToNeighbor) {
                UP -> neighbor.connectsTo.contains(DOWN)
                DOWN -> neighbor.connectsTo.contains(UP)
                LEFT -> neighbor.connectsTo.contains(RIGHT)
                RIGHT -> neighbor.connectsTo.contains(LEFT)
                else -> error("Should not happen")
            }
            return connectsToNeighbor && neighborConnectsToThis
        }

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
        computeGrid(input)
            .fixMainboard()
            .computePrintingTime()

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

    fun solvePart2(): Long =
        computeGrid(input)
            .fixMainboard()
            .findLoop()
            .computePrintingTime()

    private fun Matrix<Tile>.findLoop(): Matrix<Tile> {
        val undamaged = findAll(DAMAGED).toList().sortedBy { it.x * 100000 + it.y }
        val fixedTraces = find(undamaged, this, mapOf())
        fixedTraces!!.forEach { (coord, tile) ->
            this[coord] = tile
        }
        println(this)
        return this
    }

    private fun find(
        undamaged: List<Coord>,
        grid: Matrix<Tile>,
        fixedTraces: Map<Coord, Tile>
    ): Map<Coord, Tile>? {
        if (undamaged.isEmpty()) return if (isSingleLoop(grid, fixedTraces)) fixedTraces else null
        val current = undamaged.first()
        return findCandidates(current, grid, fixedTraces).firstNotNullOfOrNull { candidate ->
            find(undamaged.drop(1), grid, fixedTraces + (current to candidate))
        }
    }

    private fun isSingleLoop(grid: Matrix<Tile>, fixedTraces: Map<Coord, Tile>): Boolean {
        val newGrid = grid.copy()
        fixedTraces.forEach { (coord, tile) ->
            newGrid[coord] = tile
        }
        println(newGrid)
        println()

        val seen = mutableSetOf<Coord>()
        val stack = Stack<Coord>()
        stack.add(Coord(0, 0))
        while (stack.isNotEmpty()) {
            val current = stack.pop()
            val newSeen = current.neighbors()
                .filterNot { seen.contains(it) }
                .filter { grid.isInsideBounds(it) }
                .filter { neighbor ->
                    val neighborTile = get(neighbor, grid, fixedTraces)
                    get(current, grid, fixedTraces).connectsBothWays(neighborTile, neighbor - current)
                }
            if (newSeen.isEmpty()) break
            seen.addAll(newSeen)
        }
        val isSingle = seen.size == grid.toMap().size
        println(isSingle)
        return isSingle
    }

    private fun findCandidates(
        current: Coord,
        grid: Matrix<Tile>,
        fixedTraces: Map<Coord, Tile>
    ): List<Tile> =
        Tile.entries
            .filterNot { it == DAMAGED || it == OBSTRUCTION }
            .filter { tile ->
                //println("Tile: $tile")
                val anyMatch = grid.neighbors(current).all { neighbor ->
                    val neighborTile = get(neighbor, grid, fixedTraces)
                    val isMatch = neighborTile == DAMAGED || tile.isCompatible(neighborTile, neighbor - current)
                    //println("$current neighbor $neighbor $neighborTile match: $isMatch")
                    isMatch
                }
                //println("allMatch: $anyMatch")
                //println()
                anyMatch
            }

    private fun get(
        coord: Coord,
        grid: Matrix<Tile>,
        fixedTraces: Map<Coord, Tile>
    ): Tile = fixedTraces[coord] ?: grid[coord]

}
