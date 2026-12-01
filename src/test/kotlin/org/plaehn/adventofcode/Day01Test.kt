package org.plaehn.adventofcode

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import org.plaehn.adventofcode.common.readLines

class Day01Test {

    @Test
    fun `Part 1 Test Input`() {
        val input = this::class.java.readLines("01_test.txt")

        assertThat(Day01(input).solvePart1()).isEqualTo(186276)
    }

    @Test
    fun `Part 1 Puzzle Input`() {
        val input = this::class.java.readLines("01.txt")

        assertThat(Day01(input).solvePart1()).isEqualTo(41573070)
    }

    @Test
    fun `Part 2 Test Input`() {
        val input = this::class.java.readLines("01_test.txt")

        assertThat(Day01(input).solvePart2()).isEqualTo(193050)
    }

    @Test
    fun `Part 2 Puzzle Input`() {
        val input = this::class.java.readLines("01.txt")

        assertThat(Day01(input).solvePart2()).isEqualTo(171338496)
    }
}