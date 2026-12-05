package org.plaehn.adventofcode

class Day04(
    private val barcodes: List<String>
) {

    fun solvePart1(): Int =
        barcodes.sumOf { barcode ->
            computeMinimumPrefixLength(barcode)
        }

    private fun computeMinimumPrefixLength(barcode: String): Int {
        (1..barcode.length).forEach { prefixLength ->
            if (isMatch(prefixLength, barcode)) return prefixLength
        }
        throw IllegalStateException("Should not get here")
    }

    private fun isMatch(prefixLength: Int, barcode: String): Boolean {
        barcode.chunkedSequence(prefixLength).fold("?".repeat(prefixLength)) { resolved, chunk ->
            resolve(resolved, chunk) ?: return false
        }
        return true
    }

    private fun resolve(resolved: String, chunk: String): String? =
        resolved.take(chunk.length).zip(chunk).map { (lhs, rhs) ->
            when {
                lhs == rhs -> lhs
                lhs == '?' -> rhs
                rhs == '?' -> lhs
                else -> return null
            }
        }.joinToString("")

    fun solvePart2(): Int = 0
}
