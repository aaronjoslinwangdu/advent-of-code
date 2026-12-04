package aoc

import aoc.solutions.Day01
import aoc.solutions.Day02
import aoc.solutions.Day03
import aoc.solutions.Solution
import java.io.File

val solutions = sortedMapOf<Int, Solution>(
    1 to Day01(),
    2 to Day02(),
    3 to Day03(),
)

sealed interface Choice {
    data object Quit : Choice
    data object Latest : Choice
    data class Run(val day: Int) : Choice
}

fun String.parse() = when {
    this == "quit" -> Choice.Quit
    this.isEmpty() -> Choice.Latest
    else -> Choice.Run(this.toIntOrNull() ?: -1)
}

fun main() {
    while (true) {
        println("Options")
        println("  {day}   : Run solution for {day}")
        println("  (enter) : Run latest solution")
        println("  quit    : Quit the program\n")
        print("Choice: ")
        val userInput = readln()
        val day: Int = when (val parsed = userInput.parse()) {
            is Choice.Quit -> break
            is Choice.Latest -> solutions.lastKey()
            is Choice.Run -> parsed.day
        }
        val solution = solutions[day] ?: run {
            println("\nValid selections: ${solutions.keys.joinToString()}\n")
            continue
        }
        val normalized = day.toString().padStart(2, '0')
        val lines = File("src/main/resources/inputs/$normalized.txt").readLines()
        val (partOne, partTwo) = solution.solve(lines)
        println("\nSolution for Day $normalized:")
        println("  Part 1  : $partOne")
        println("  Part 2  : $partTwo\n")
    }
}
