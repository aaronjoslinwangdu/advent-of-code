package aoc.solutions

class Day03 : Solution {
    /**
     * Solution for [day 3](https://adventofcode.com/2026/day/3).
     *
     * Part One: 275
     * Part Two: 906
     */
    override fun solve(lines: List<String>): Pair<String, String> {
        val points = lines.flatMapIndexed { row, line ->
            line.withIndex()
                .filter { (_, value) -> value == '#' }
                .map { (col, value) -> Point(row, col) }
        }
        val lookup = points.toSet()

        val (squares, rotated) = points.withIndex().fold(Acc(0, 0.0)) { acc, (index, a) ->
            points.subList(index + 1, points.size).fold(acc) { inner, b ->
                inner.next(a, b, lookup)
            }
        }

        return Pair(squares.toString(), rotated.toInt().toString())
    }

    data class Point(val row: Int, val col: Int) {
        operator fun plus(v: Vector) = Point(row + v.dRow, col + v.dCol)
        operator fun minus(p: Point) = Vector(p.row - row, p.col - col)
    }

    data class Vector(val dRow: Int, val dCol: Int) {
        fun rotateClockwise() = Vector(-dCol, dRow)
    }

    data class Acc(val squares: Int, val rotated: Double) {
        fun next(a: Point, b: Point, points: Set<Point>): Acc {
            // part 1
            val isSquare = if (
                b.row - a.row == b.col - a.col &&
                Point(a.row, b.col) in points &&
                Point(b.row, a.col) in points
            ) 1 else 0

            // part 2
            // only contribute 1/2 bc each square gets counted twice when points are
            // top left and right AND top right and bot right since we rotate clockwise
            val v = (a - b).rotateClockwise()
            val isRotated =
                if (a + v in points && b + v in points) 0.5 else 0.0

            return copy(squares = squares + isSquare, rotated = rotated + isRotated)
        }
    }
}
