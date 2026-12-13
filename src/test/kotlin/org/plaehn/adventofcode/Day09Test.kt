package org.plaehn.adventofcode

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import org.plaehn.adventofcode.common.readLines

class Day09Test {

    @Test
    fun `Part 1 Small Test Input`() {
        val input = this::class.java.readLines("09_small_test.txt")

        assertThat(Day09(input).solvePart1()).isEqualTo(290521)
    }

    @Test
    fun `Part 1 Test Input`() {
        val input = this::class.java.readLines("09_test.txt")

        assertThat(Day09(input).solvePart1()).isEqualTo(1853455)
    }

    @Test
    fun `Part 1 Puzzle Input`() {
        val input = this::class.java.readLines("09.txt")

        assertThat(Day09(input).solvePart1()).isEqualTo(8001818878)
    }

    @Test
    fun `Part 2 Small Test Input`() {
        val input = this::class.java.readLines("09_small_test.txt")

        assertThat(Day09(input).solvePart2()).isEqualTo(662985)
    }

    @Test
    fun `Part 2 Test Input`() {
        val input = this::class.java.readLines("09_test.txt")

        assertThat(Day09(input).solvePart2()).isEqualTo(2663193)
    }

    @Test
    fun `Part 2 Puzzle Input`() {
        val input = this::class.java.readLines("09.txt")

        assertThat(Day09(input).solvePart2()).isEqualTo(-1)
    }
}