package de.cramer.adventofcode.year2026.day1

import de.cramer.adventofcode.utils.checkTestResult
import de.cramer.adventofcode.utils.readInput
import de.cramer.adventofcode.utils.readTestInput
import de.cramer.adventofcode.utils.runProblem01
import de.cramer.adventofcode.utils.runProblem02

fun main() {
    val testInput = readTestInput().parse()
    val testResult01 = problem01(testInput)
    checkTestResult(testResult01, 186276UL)
    val testResult02 = problem02(testInput)
    checkTestResult(testResult02, 193050UL)

    val input = readInput().parse()
    runProblem01 { problem01(input) }
    runProblem02 { problem02(input) }
}

private fun problem01(input: Map<ULong, Int>): ULong {
    return input.asSequence()
        .sortedByDescending { (_, count) -> count }
        .take(3)
        .map { (n) -> n }
        .reduce { a, b -> a * b }
}

private fun problem02(input: Map<ULong, Int>): ULong {
    return input.asSequence()
        .sortedBy { (_, count) -> count }
        .take(3)
        .map { (n) -> n }
        .reduce { a, b -> a * b }
}

private fun String.parse(): Map<ULong, Int> {
    return lineSequence()
        .map { it.toULong() }
        .groupingBy { it }
        .eachCount()
}
