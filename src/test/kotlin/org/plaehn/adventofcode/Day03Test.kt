package org.plaehn.adventofcode

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import org.plaehn.adventofcode.common.chunkByBlankLines
import org.plaehn.adventofcode.common.readLines
import org.plaehn.adventofcode.common.slurp

class Day03Test {

    @Test
    fun `Part 1 Test Input 1 Square`() {
        val grids = this::class.java.slurp("03_test_01_square.txt").chunkByBlankLines()

        grids.forEach { grid ->
            assertThat(Day03(grid).solvePart1()).isEqualTo(1)
        }
    }

    @Test
    fun `Part 1 Test Input 2 Square`() {
        val grids = this::class.java.slurp("03_test_02_squares.txt").chunkByBlankLines()

        grids.forEach { grid ->
            assertThat(Day03(grid).solvePart1()).isEqualTo(2)
        }
    }

    @Test
    fun `Part 1 Test Input 5 Squares`() {
        val grids = this::class.java.slurp("03_test_05_squares.txt").chunkByBlankLines()

        grids.forEach { grid ->
            assertThat(Day03(grid).solvePart1()).isEqualTo(5)
        }
    }

    @Test
    fun `Part 1 Test Input 30 Squares`() {
        val grids = this::class.java.slurp("03_test_30_squares.txt").chunkByBlankLines()

        grids.forEach { grid ->
            assertThat(Day03(grid).solvePart1()).isEqualTo(30)
        }
    }

    @Test
    fun `Part 1 Puzzle Input`() {
        val grid = this::class.java.readLines("03.txt")

        assertThat(Day03(grid).solvePart1()).isEqualTo(377)
    }

    @Test
    fun `Part 2 Test Input 1 Square`() {
        val grids = this::class.java.slurp("03_part_2_test_001_square.txt").chunkByBlankLines()

        grids.forEach { grid ->
            assertThat(Day03(grid).solvePart2()).isEqualTo(1)
        }
    }

    @Test
    fun `Part 2 Test Input 5 Squares`() {
        val grids = this::class.java.slurp("03_part_2_test_005_squares.txt").chunkByBlankLines()

        grids.forEach { grid ->
            assertThat(Day03(grid).solvePart2()).isEqualTo(5)
        }
    }

    @Test
    fun `Part 2 Test Input 6 Squares`() {
        val grids = this::class.java.slurp("03_part_2_test_006_squares.txt").chunkByBlankLines()

        grids.forEach { grid ->
            assertThat(Day03(grid).solvePart2()).isEqualTo(6)
        }
    }

    @Test
    fun `Part 2 Test Input 196 Squares`() {
        val grids = this::class.java.slurp("03_part_2_test_196_squares.txt").chunkByBlankLines()

        grids.forEach { grid ->
            assertThat(Day03(grid).solvePart2()).isEqualTo(196)
        }
    }

    @Test
    fun `Part 2 Puzzle Input`() {
        val grid = this::class.java.readLines("03.txt")

        assertThat(Day03(grid).solvePart2()).isEqualTo(1773)
    }
}