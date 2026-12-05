package org.plaehn.adventofcode

import kotlin.math.ceil

class Day04(
    private val barcodes: List<String>
) {

    fun solvePart1(): Int =
        barcodes.sumOf { barcode ->
            computeMinimumInstructions(barcode)
        }

    private fun computeMinimumInstructions(barcode: String): Int =
        explodeWildcards(barcode).minOf { candidate ->
            computeMinimumPrefixLength(candidate)
        }

    private fun explodeWildcards(barcode: String): List<String> =
        barcode.fold(listOf("")) { frontiers, color ->
            if (color == '?') {
                frontiers.flatMap { frontier ->
                    COLORS.map { frontier + it }
                }
            } else {
                frontiers.map { it + color }
            }
        }

    private fun computeMinimumPrefixLength(candidate: String): Int {
        (1..candidate.length).forEach { prefixLength ->
            val repeatCount = computeRepeatCount(candidate.length, prefixLength)
            val repeatedPrefix = candidate.take(prefixLength).repeat(repeatCount)
            if (repeatedPrefix.startsWith(candidate)) {
                return prefixLength
            }
        }
        throw IllegalStateException("Should not get here")
    }

    private fun computeRepeatCount(candidateLength: Int, prefixLength: Int): Int =
        ceil(candidateLength * 1.0 / prefixLength).toInt()

    fun solvePart2(): Int = 0

    private companion object {
        val COLORS = setOf('r', 'o', 'y', 'g', 'b', 'v')
    }
}
