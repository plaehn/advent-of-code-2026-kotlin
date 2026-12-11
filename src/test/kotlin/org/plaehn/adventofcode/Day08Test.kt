package org.plaehn.adventofcode

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import org.plaehn.adventofcode.common.readLines

class Day08Test {

    @Test
    fun `Part 1 Test Input`() {
        val input = this::class.java.readLines("08_test.txt")

        assertThat(Day08(input).solvePart1()).isEqualTo("dceacbed")
    }

    @Test
    fun `Part 1 Puzzle Input`() {
        val input = this::class.java.readLines("08.txt")

        assertThat(Day08(input).solvePart1()).isEqualTo("kqrbhfpvqrpfkqrb")
    }

    @Test
    fun `Part 2 Test Input`() {
        val input = this::class.java.readLines("08_test.txt")

        assertThat(Day08(input).solvePart2()).isEqualTo("edebcaac")
    }

    @Test
    fun `Part 2 Puzzle Input`() {
        val input = this::class.java.readLines("08.txt")

        assertThat(Day08(input).solvePart2()).isEqualTo("bhffprqvpbhqkfqv")
    }
}