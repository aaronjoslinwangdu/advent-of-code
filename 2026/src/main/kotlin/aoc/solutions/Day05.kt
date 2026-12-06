package aoc.solutions

class Day05 : Solution {
    /**
     * Solution for [day 5](https://adventofcode.com/2026/day/5).
     *
     * Part One: 23444
     * Part Two: 40914088
     */
    override fun solve(lines: List<String>): Pair<String, String> {
        val buttons = lines[0].split(" ").map { Button.from(it) }
        val reachableInThree = (1..3)
            .fold(Acc(setOf(0), setOf(0))) { acc, _ -> acc.next(buttons) }
            .let { (all, _) -> all.reduce { total, num -> num + total } }
        val reachable =
            generateSequence(Acc(setOf(0), setOf(0))) { it.next(buttons) }
                .first { it.next.isEmpty() }
                .let { (all, _) -> all.reduce { total, num -> num + total } }
        return Pair(reachableInThree.toString(), reachable.toString())
    }


    data class Acc(val all: Set<Int>, val next: Set<Int>) {
        fun next(buttons: List<Button>): Acc {
            val new = next.flatMap { num ->
                buttons.map { button ->
                    button.press(num.toChars())
                }
            }.toSet() - all
            return copy(all = all + new, next = new)
        }

        fun Int.toChars() = toString().map { it.toString() }
    }

    sealed interface Button {
        fun press(digits: List<String>): Int

        abstract class Parser(
            val regex: Regex,
            val handle: (MatchResult.Destructured) -> Button,
        )

        data class Append(val value: Int) : Button {
            override fun press(digits: List<String>): Int = when {
                digits.size > 3 -> digits.joinToString("").toInt()
                digits.firstOrNull() == "0" -> value
                else -> (digits + value.toString()).joinToString("").toInt()
            }


            companion object : Parser(
                Regex("""\[(\d)\]"""),
                { (a) -> Append(a.toInt()) }
            )
        }

        data class Multiply(val value: Int) : Button {
            override fun press(digits: List<String>): Int {
                val current = digits.joinToString("")
                val new = current.toInt() * value
                return if (new.toString().length > 4) current.toInt() else new
            }

            companion object : Parser(
                Regex("""\[\*(\d)\]"""),
                { (a) -> Multiply(a.toInt()) }
            )
        }

        data class Divide(val value: Int) : Button {
            override fun press(digits: List<String>): Int = digits.joinToString("").toInt() / value

            companion object : Parser(
                Regex("""\[/(\d)\]"""),
                { (a) -> Divide(a.toInt()) }
            )
        }

        data class Replace(val from: Int, val to: Int) : Button {
            override fun press(digits: List<String>): Int =
                digits.joinToString("") { if (it.toInt() == from) to.toString() else it }.toInt()

            companion object : Parser(
                Regex("""\[(\d)->(\d)\]"""),
                { (from, to) -> Replace(from.toInt(), to.toInt()) }
            )
        }

        data object Octal : Button, Parser(Regex("""\[oct\]"""), { Octal }) {
            override fun press(digits: List<String>): Int {
                val current = digits.joinToString("")
                val octal = current.toInt().toString(8)
                return if (octal.length > 4) current.toInt() else octal.toInt()
            }
        }

        data object Backspace : Button, Parser(Regex("""\[bksp\]"""), { Backspace }) {
            override fun press(digits: List<String>): Int =
                if (digits.size < 2) 0 else digits.dropLast(1).joinToString("").toInt()
        }

        companion object {
            private val parsers: List<Parser> = listOf(Append, Multiply, Divide, Replace, Octal, Backspace)

            fun from(s: String): Button =
                parsers.firstNotNullOf { parser -> parser.regex.matchEntire(s)?.destructured?.let(parser.handle) }
        }
    }
}
