package de.cramer.adventofcode.year2026.day2

import de.cramer.adventofcode.utils.checkTestResult
import de.cramer.adventofcode.utils.readInput
import de.cramer.adventofcode.utils.readTestInput
import de.cramer.adventofcode.utils.readTestInput2
import de.cramer.adventofcode.utils.runProblem01
import de.cramer.adventofcode.utils.runProblem02

fun main() {
    val testInput = readTestInput().parse()
    val testInput2 = readTestInput2().parse()
    val testResult01 = problem01(testInput)
    checkTestResult(testResult01, 35)
    val testResult02 = problem02(testInput2)
    checkTestResult(testResult02, 32)

    val input = readInput().parse()
    runProblem01 { problem01(input) }
    runProblem02 { problem02(input) }
}

private fun problem01(input: List<Waypoint>): Int {
    return sequence {
        yield(Waypoint.RED)
        yieldAll(input)
    }
        .zipWithNext { a, b -> a.distanceTo(b) }
        .sum()
}

private fun problem02(input: List<Waypoint>): Int {
    val waypoints = input.groupingBy { it }.eachCount().toMutableMap()

    var current = Waypoint.RED
    var totalDistance = 0
    while (waypoints.isNotEmpty()) {
        val (next, distance) = waypoints.asSequence()
            .map { (other) -> other to current.distanceTo(other) }
            .maxBy { (_, distance) -> distance }
        val count = waypoints.remove(next)!!
        current = next
        totalDistance += distance + (count - 1) * Waypoint.entries.size
    }
    return totalDistance
}

private fun String.parse(): List<Waypoint> {
    return toCharArray()
        .map { Waypoint.entries.first { w -> w.shortName == it } }
}

private enum class Waypoint(
    val shortName: Char,
) {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v'),
    ;

    fun distanceTo(other: Waypoint): Int {
        val rawDistance = other.ordinal - ordinal
        return if (rawDistance == 0) Waypoint.entries.size else rawDistance.mod(Waypoint.entries.size)
    }
}
