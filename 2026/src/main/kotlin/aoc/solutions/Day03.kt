package aoc.solutions

class Day03 : Solution {
    /**
     * Solution for [day 3](https://adventofcode.com/2026/day/3).
     *
     * Part One: 275
     * Part Two: 906
     */
    override fun solve(lines: List<String>): Pair<String, String> {
        var squares = 0
        var rotatedSquares = 0
        for ((i, line) in lines.withIndex()) {
            for ((j, char) in line.withIndex()) {
                rotatedSquares += countRotatedSquares(i, j, lines)
                if (lines[i][j] == '#') {
                    squares += countSquares(i, j, lines)
                }
            }
        }
        return Pair(squares.toString(), rotatedSquares.toString())
    }

    private fun countSquares(i: Int, j: Int, lines: List<String>): Int {
        val m = lines.size
        val n = lines[0].length
        var c = 1
        var squares = 0
        while (i + c < m && j + c < n) {
            val isSquare = sequenceOf(
                lines[i][j + c],
                lines[i + c][j],
                lines[i + c][j + c]
            ).all { it == '#' }
            if (isSquare) squares += 1
            c += 1
        }
        return squares
    }

    private fun countRotatedSquares(i: Int, j: Int, lines: List<String>): Int {
        val m = lines.size
        val n = lines[0].length
        var c = 1
        var rotated = 0
        while (i + c < m && j + c < n) {
            val leftToRight = lines[i].slice(j..j + c)
            val topToBot = lines.slice(i + 1 until i + c).map { it[j + c] }.joinToString("")
            val rightToLeft = lines[i + c].slice(j + c downTo j)
            val botToTop = lines.slice(i + c - 1 downTo i + 1).map { it[j] }.joinToString("")
            val line = leftToRight + topToBot + rightToLeft + botToTop
            for (mod in 0 until c) {
                val isSquare =
                    line.filterIndexed { index, char -> index % c == mod && char == '#' }.length == 4
                if (isSquare) {
                    rotated += 1
                }
            }
            c += 1
        }
        return rotated
    }
}
