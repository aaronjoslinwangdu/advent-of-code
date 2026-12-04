import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import org.gradle.api.tasks.options.Option

abstract class GenerateDay : DefaultTask() {
    @get:Input
    @get:Option(option = "day", description = "The day to generate a solution file for")
    abstract val input: Property<Int>

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    @TaskAction
    fun generateSolutionFile() {
        val day = input.get().toString().padStart(2, '0')
        writeSolution(day)
        writeRegistry()
        println("Generated Day$day.kt and Registry.kt")
    }

    private fun writeSolution(day: String) {
        val file = outputDir.file("Day$day.kt").get().asFile
        if (file.exists()) {
            throw GradleException("Solution file exists at ${file.path}")
        }
        file.writeText(
            """
package aoc.solutions

class Day$day : Solution {
    /**
     * Solution for [day ${day.toInt()}](https://adventofcode.com/2026/day/${day.toInt()}).
     *
     * Part One: ?
     * Part Two: ?
     */
    override fun solve(lines: List<String>): Pair<String, String> {
        return Pair("Part one here", "Part two here")
    }
}
    """.trimIndent()
        )
    }

    private fun writeRegistry() {
        val file = outputDir.file("Registry.kt").get().asFile
        val days = outputDir.asFileTree.filter { it.name.startsWith("Day") }.map { it.name.filter(Char::isDigit) }.sorted()
        file.writeText("package aoc.solutions\n\n")
        days.forEach { day -> file.appendText("import aoc.solutions.Day$day\n") }
        file.appendText(
            $$"""
import aoc.solutions.Solution

class Registry {
    fun get(day: String? = solutions.lastKey()): Solution =
        solutions[day] ?: throw IllegalArgumentException("No solution registered for day $day")

    companion object {
        private val solutions = sortedMapOf<String, Solution>(
"""
        )

        days.forEach { day -> file.appendText("             \"$day\" to Day$day(),\n") }
        file.appendText(
            """
        )
    }
}
        """.trimIndent()
        )
    }
}
