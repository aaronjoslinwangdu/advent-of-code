package aoc.solutions

class Day01 : Solution {
    /**
     * Solution for [day 1](https://adventofcode.com/2026/day/1).
     * 
     * Part One: 138371296
     * Part Two: 445611491
     */
    override fun solve(lines: List<String>): Pair<String, String> {
        val counts = lines
            .groupingBy { it }
            .eachCount()
            .toList()
            .sortedByDescending { (_, count) -> count }
        val partOne = counts
            .take(3)
            .fold(1) { acc, (id, _) -> acc * id.toInt() }
        val partTwo = counts
            .takeLast(3)
            .fold(1) { acc, (id, _) -> acc * id.toInt() }
        return Pair(partOne.toString(), partTwo.toString())
    }
}

