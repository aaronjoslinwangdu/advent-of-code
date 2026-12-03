package aoc.solutions

class Day02 : Solution {
    /**
     * Solution for [day 2](https://adventofcode.com/2026/day/2).
     *
     * Part One: 3397
     * Part Two: 5515
     */
    override fun solve(lines: List<String>): Pair<String, String> {
        val line = lines[0]
        val partOne = line.fold(Acc(0, 0), Acc::next)
        val partTwo = line
            .toCharArray()
            .sortedBy { SORT_ORDER.indexOf(it) }
            .fold(Acc(0, 0), Acc::next)
        return Pair(partOne.total.toString(), partTwo.total.toString())
    }

    data class Acc(val position: Int, val total: Int) {
        fun next(character: Char): Acc {
            val next = POSITIONS.indexOf(character)
            val distance =
                if (position < next) next - position else POSITIONS.length - position + next
            return copy(position = next, total = total + distance)
        }

        companion object {
            private const val POSITIONS = "roygbv"
        }
    }

    companion object {
        private const val SORT_ORDER = "rvbgyo"
    }
}
