package org.plaehn.adventofcode

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import org.plaehn.adventofcode.common.Coord
import org.plaehn.adventofcode.common.readLines

class Day07Test {

    @Test
    fun `Part 1 Test Input`() {
        val input = this::class.java.readLines("07_test.txt")

        assertThat(Day07(input).solvePart1()).isEqualTo(Coord(10185, 13797))
    }

    @Test
    fun `Part 1 Puzzle Input`() {
        val input = this::class.java.readLines("07.txt")

        assertThat(Day07(input).solvePart1()).isEqualTo(Coord(10473, 16877))
    }

    @Test
    fun `Part 2 Puzzle Input`() {
        val input = this::class.java.readLines("07.txt")

        assertThat(Day07(input).solvePart2()).isEqualTo(Coord(-1, -1))
    }
}