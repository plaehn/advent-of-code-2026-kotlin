package org.plaehn.adventofcode

class Day02(
    private val program: String
) {

    private val waypoints = "roygbv".toCharArray()

    private data class State(
        val wayPointIndex: Int,
        val distance: Int
    ) {
        operator fun plus(offset: Int): State =
            State(wayPointIndex + offset, distance + offset)
    }

    fun solvePart1(): Int =
        program.fold(State(wayPointIndex = 0, distance = 0)) { state, color ->
            state + computeDistance(state.wayPointIndex, color)
        }.distance

    private fun computeDistance(wayPointIndex: Int, color: Char): Int {
        var distance = 1
        while (getWaypoint(wayPointIndex + distance) != color) {
            distance++
        }
        return distance
    }

    private fun getWaypoint(index: Int): Char =
        waypoints[index % waypoints.size]

    fun solvePart2(): Int = 0
}
