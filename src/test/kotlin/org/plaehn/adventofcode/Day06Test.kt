package org.plaehn.adventofcode

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import org.plaehn.adventofcode.common.Coord
import org.plaehn.adventofcode.common.readLines

class Day06Test {

    @Test
    fun `Part 1 Test Input`() {
        val input = this::class.java.readLines("06_test.txt")

        assertThat(Day06(input).solvePart1()).isEqualTo(6)
    }

    @Test
    fun `Part 1 Puzzle Input`() {
        val input = this::class.java.readLines("06.txt")

        assertThat(Day06(input).solvePart1()).isEqualTo(538)
    }

    @Test
    fun `Part 2 Test Input`() {
        val input = this::class.java.readLines("06_test.txt")

        val actual = Day06(input).solvePart2(
            fixedLights = mapOf(
                1 to Coord(11, 20),
                2 to Coord(10, 22),
                3 to Coord(12, 20)
            ),
            target = 7
        )
        assertThat(actual).isEqualTo(Coord(12, 22))
    }

    @Test
    fun `Part 2 Puzzle Input`() {
        val input = this::class.java.readLines("06.txt")

        val actual = Day06(input).solvePart2(
            fixedLights = mapOf(
                1 to Coord(47, 30),
                2 to Coord(29, 59),
                3 to Coord(56, 35)
            ),
            target = 2026
        )
        assertThat(actual).isEqualTo(Coord(41, 52))
    }
}