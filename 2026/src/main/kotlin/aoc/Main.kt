package aoc

import aoc.solutions.Registry
import aoc.solutions.Solution
import java.io.File

fun main() {
    print("\nEnter day: ")
    val choice = readln()
    val day = when {
        choice.isEmpty() -> null
        else -> choice.toIntOrNull()
    }?.run { toString().padStart(2, '0') }
    val input = File("src/main/resources/inputs/$day.txt").readLines()
    val (partOne, partTwo) = Registry().get(day).solve(input)
    println("\nSolution for day $day:")
    println("  Part 1: $partOne")
    println("  Part 2: $partTwo\n")
}
