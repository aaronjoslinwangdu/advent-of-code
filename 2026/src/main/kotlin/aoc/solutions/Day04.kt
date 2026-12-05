package aoc.solutions

class Day04 : Solution {
    /**
     * Solution for [day 4](https://adventofcode.com/2026/day/4).
     *
     * Part One: 7971
     * Part Two: 1655
     */
    override fun solve(lines: List<String>): Pair<String, String> {
        val instructions = lines.sumOf { it.instructions() }
        val singleInstruction = lines.joinToString("").instructions()
        return Pair(instructions.toString(), singleInstruction.toString())
    }

    fun String.instructions(): Int = (1..length).first { instructionLength ->
        (0 until instructionLength).all { start ->
            (start until length step instructionLength)
                .map { this[it] }
                .filter { it != '?' }
                .distinct().size <= 1
        }
    }
}
