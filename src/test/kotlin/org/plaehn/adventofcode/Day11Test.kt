package org.plaehn.adventofcode

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import org.plaehn.adventofcode.common.readLines

class Day11Test {

    @Test
    fun `Part 1 Test Input`() {
        val input = this::class.java.readLines("11_test.txt")

        assertThat(Day11(input).solvePart1()).isEqualTo(3545)
    }

    @Test
    fun `Part 1 Puzzle Input`() {
        val input = this::class.java.readLines("11.txt")

        assertThat(Day11(input).solvePart1()).isEqualTo(6239292)
    }

    @Test
    fun `Part 2 Small Input`() {
        val input = this::class.java.readLines("11_test.txt")

        assertThat(Day11(input).solvePart2()).isEqualTo(40)
    }

    @Test
    fun `Part 2 Puzzle Input`() {
        val input = this::class.java.readLines("11.txt")

        assertThat(Day11(input).solvePart2()).isEqualTo(188454573667360)
    }
}