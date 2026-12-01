package org.plaehn.adventofcode.common

import kotlin.math.max
import kotlin.math.min

fun IntRange.size(): Int =
    this.last - this.first + 1

fun IntRange.overlaps(other: IntRange): Boolean =
    max(first, other.first) <= min(last, other.last)