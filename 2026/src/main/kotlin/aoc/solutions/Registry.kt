package aoc.solutions

import aoc.solutions.Day01
import aoc.solutions.Day02
import aoc.solutions.Day03
import aoc.solutions.Day04
import aoc.solutions.Day05

import aoc.solutions.Solution

class Registry {
    fun get(day: String? = solutions.lastKey()): Solution =
        solutions[day] ?: throw IllegalArgumentException("No solution registered for day $day")

    companion object {
        private val solutions = sortedMapOf<String, Solution>(
             "01" to Day01(),
             "02" to Day02(),
             "03" to Day03(),
             "04" to Day04(),
             "05" to Day05(),
        )
    }
}