package org.plaehn.adventofcode

class Day02(
    private val program: String
) {

    private val waypoints = "roygbv".toCharArray()

    fun solvePart1(): Int =
        program.fold(State(wayPointIndex = 0, distance = 0)) { state, color ->
            state + computeDistance(state.wayPointIndex, color)
        }.distance

    fun solvePart2(): Int =
        program.fold(State(wayPointIndex = 0, distance = 0, remainingColors = program.toMutableList())) { state, _ ->
            val maxDistanceColor =
                state.remainingColors.maxBy { color -> computeDistance(state.wayPointIndex, color) }
            (state + computeDistance(state.wayPointIndex, maxDistanceColor))
                .copy(remainingColors = state.remainingColors - maxDistanceColor)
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

    private data class State(
        val wayPointIndex: Int,
        val distance: Int,
        val remainingColors: List<Char> = emptyList()
    ) {
        operator fun plus(offset: Int): State =
            State(wayPointIndex + offset, distance + offset)
    }
}
