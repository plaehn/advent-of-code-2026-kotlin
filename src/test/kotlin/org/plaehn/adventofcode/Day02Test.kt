package org.plaehn.adventofcode

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import org.plaehn.adventofcode.common.slurp

class Day02Test {

    @Test
    fun `Part 1 Test Input`() {
        assertThat(Day02("obbvb").solvePart1()).isEqualTo(16)
        assertThat(Day02("roygbv").solvePart1()).isEqualTo(11)
        assertThat(Day02("vbgyor").solvePart1()).isEqualTo(30)
        assertThat(Day02("vvvvvv").solvePart1()).isEqualTo(35)
    }

    @Test
    fun `Part 1 Puzzle Input`() {
        val input = this::class.java.slurp("02.txt")

        assertThat(Day02(input).solvePart1()).isEqualTo(3415)
    }

    @Test
    fun `Part 2 Test Input`() {
        assertThat(Day02("rybryb").solvePart2()).isEqualTo(32)
        assertThat(Day02("vrvbvg").solvePart2()).isEqualTo(33)
        assertThat(Day02("groovyyoyo").solvePart2()).isEqualTo(55)
        assertThat(Day02("roygbvroygbvroygbv").solvePart2()).isEqualTo(103)
    }

    @Test
    fun `Part 2 Puzzle Input`() {
        val input = this::class.java.slurp("02.txt")

        assertThat(Day02(input).solvePart2()).isEqualTo(5467)
    }
}