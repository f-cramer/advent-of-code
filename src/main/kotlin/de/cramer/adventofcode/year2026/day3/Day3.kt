package de.cramer.adventofcode.year2026.day3

import de.cramer.adventofcode.utils.checkTestResult
import de.cramer.adventofcode.utils.readInput
import de.cramer.adventofcode.utils.readTestInput
import de.cramer.adventofcode.utils.readTestInput2
import de.cramer.adventofcode.utils.runProblem01
import de.cramer.adventofcode.utils.runProblem02
import de.cramer.adventofcode.utils.vector.Vector
import kotlin.math.abs

fun main() {
    val testInput = readTestInput().parse()
    val testInput2 = readTestInput2().parse()
    val testResult01 = problem01(testInput)
    checkTestResult(testResult01, 1)
    val testResult02 = problem02(testInput2)
    checkTestResult(testResult02, 5)

    val input = readInput().parse()
    runProblem01 { problem01(input) }
    runProblem02 { problem02(input) }
}

private fun problem01(input: List<Vector>): Int {
    val inputSet = input.toSet()
    val squares = mutableSetOf<Square>()
    for (p1 in inputSet) {
        for ((p2x, _) in input.filter { it != p1 && it.y == p1.y }) {
            val p2 = Vector(p2x, p1.y)
            val width = abs(p1.x - p2.x)
            val p3s = listOf(Vector(p2.x, p2.y - width), Vector(p2.x, p2.y + width))
                .filter { it in inputSet }
            for (p3 in p3s) {
                val p4 = Vector(p1.x, p3.y)
                if (p4 in inputSet) {
                    val width = p3.x - p1.x
                    val height = p3.y - p1.y
                    if (width == height) {
                        squares += Square(p1, p2, p3, p4)
                    }
                }
            }
        }
    }
    return squares.size
}

private fun problem02(input: List<Vector>): Int {
    val inputSet = input.toSet()
    val squares = mutableSetOf<Square>()
    for (p1 in inputSet) {
        for (p2 in input.filter { it != p1 }) {
            val diff = p2 - p1
            val p3 = p2 + Vector(-diff.y, diff.x)
            val p4 = p3 - diff
            if (p3 in inputSet && p4 in inputSet) {
                squares += Square(p1, p2, p3, p4)
            }
        }
    }
    return squares.size
}

private fun String.parse(): List<Vector> {
    return lines()
        .flatMapIndexed { y, s -> s.toCharArray().mapIndexed { x, ch -> if (ch == '#') Vector(x, y) else null } }
        .filterNotNull()
}

@ConsistentCopyVisibility
private data class Square private constructor(
    val topLeft: Vector,
    val topRight: Vector,
    val bottomLeft: Vector,
    val bottomRight: Vector,
) {
    companion object {
        private val vectorComparator = compareBy<Vector> { it.y }.thenBy { it.x }

        operator fun invoke(p1: Vector, p2: Vector, p3: Vector, p4: Vector): Square {
            val points = sortedSetOf(vectorComparator, p1, p2, p3, p4)
            if (points.size != 4) {
                error("cannot create square from only ${points.size} distinct points $points")
            }

            val pointsList = points.toList()
            val topLeft = pointsList[0]
            val topRight = pointsList[1]
            val bottomLeft = pointsList[2]
            val bottomRight = pointsList[3]

            return Square(topLeft, topRight, bottomLeft, bottomRight)
        }
    }
}
