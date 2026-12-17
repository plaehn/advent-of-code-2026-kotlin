package org.plaehn.adventofcode

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import org.plaehn.adventofcode.common.slurp

class Day10Test {

    @Test
    fun `Part 1 Test Input`() {
        val input = this::class.java.slurp("10_test.txt")

        assertThat(Day10(input).solvePart1()).isEqualTo(48384)
    }

    @Test
    fun `Part 1 Puzzle Input`() {
        val input = this::class.java.slurp("10.txt")

        assertThat(Day10(input).solvePart1()).isEqualTo(37021630464)
    }

    @Test
    fun `Part 2 Test Input`() {
        val input = this::class.java.slurp("10_test.txt")

        assertThat(Day10(input).solvePart2()).isEqualTo(11424)
    }

    @Test
    fun `Part 2 Puzzle Input`() {
        val input = this::class.java.slurp("10.txt")

        assertThat(Day10(input).solvePart2()).isEqualTo(-1)
    }
}