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

        fun isDamaged(): Boolean =
            this == DAMAGED

        fun isUndamaged(): Boolean =
            this in setOf(VERTICAL, HORIZONTAL, RIGHT_BOTTOM, LEFT_BOTTOM, RIGHT_TOP, LEFT_TOP)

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
            .fixMainboard().also { printlnIfEnabled(it.toString()) }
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
        val state = State(
            previous = Coord(0, 0),
            current = Coord(1, 0),
            grid = this,
            seenUndamagedTraces = setOf(Coord(0, 0)),
            fixedTraces = mapOf(),
            obstructionCount = findAll(OBSTRUCTION).size
        )
        val finalState = find(state)
        finalState!!.fixedTraces.forEach { (coord, tile) ->
            this[coord] = tile
        }
        printlnIfEnabled(this.toString())
        return this
    }

    private data class State(
        val previous: Coord,
        val current: Coord,
        val seenUndamagedTraces: Set<Coord>,
        val fixedTraces: Map<Coord, Tile>,
        val grid: Matrix<Tile>,
        val obstructionCount: Int
    ) {
        fun tileAt(coord: Coord): Tile = fixedTraces[coord] ?: grid[coord]

        fun seenOrFixed(coord: Coord): Boolean = coord in seenUndamagedTraces || coord in fixedTraces

        override fun toString(): String {
            val red = "\u001b[31m"
            val reset = "\u001b[0m"
            val currentGrid = (0..<grid.width()).joinToString("\n") { col ->
                "\t\t" + (0..<grid.height()).joinToString("") { row ->
                    val coord = Coord(row, col)
                    if (seenOrFixed(coord)) {
                        red + tileAt(coord).toString() + reset
                    } else {
                        tileAt(coord).toString()
                    }
                }
            }
            return "\n\tprevious:      $previous" +
                    "\n\tcurrent:       $current" +
                    "\n\tseenUndamaged: $seenUndamagedTraces" +
                    "\n\tfixedTraces:   $fixedTraces" +
                    "\n\tcurrentGrid:\n" + currentGrid
        }
    }

    private fun find(state: State): State? {
        with(state) {
            printlnIfEnabled("")
            printlnIfEnabled("State:      $state")

            if (!grid.isInsideBounds(current)) return null
            if (tileAt(current) == OBSTRUCTION) return null
            if (current == Coord(0, 0)) {
                val gridSize = grid.width() * grid.height()
                val finished = fixedTraces.size + seenUndamagedTraces.size == gridSize - obstructionCount
                return if (finished) state else null
            }
            if (current in seenUndamagedTraces) return null
            if (current in fixedTraces) return null

            val comingFrom = (current - previous) * -1
            printlnIfEnabled("comingFrom: $comingFrom")
            val goingTos = (tileAt(current).connectsTo - comingFrom)
            printlnIfEnabled("goingTos:   $goingTos")
            if (tileAt(current).isUndamaged()) {
                printlnIfEnabled("Current is undamaged")
                if (goingTos.size != 1) return null
                val newState = State(
                    previous = current,
                    current = current + goingTos.single(),
                    seenUndamagedTraces = seenUndamagedTraces + current,
                    fixedTraces = fixedTraces,
                    grid = grid,
                    obstructionCount = obstructionCount
                )
                return find(newState)

            } else if (tileAt(current).isDamaged()) {
                printlnIfEnabled("Current is damaged")
                return goingTos.firstNotNullOfOrNull { goingTo ->
                    val tile = Tile.entries
                        .filter { it.isUndamaged() }
                        .single { it.connectsTo.containsAll(setOf(comingFrom, goingTo)) }
                    val newState = State(
                        previous = current,
                        current = current + goingTo,
                        seenUndamagedTraces = seenUndamagedTraces,
                        fixedTraces = fixedTraces + (current to tile),
                        grid = grid,
                        obstructionCount = obstructionCount
                    )
                    find(newState)
                }
            }
        }
        error("Should not come here")
    }

    private val enablePrint = false

    private fun printlnIfEnabled(string: String) {
        if (enablePrint) println(string)
    }
}

