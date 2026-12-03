import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import org.gradle.api.tasks.options.Option
import java.io.File

abstract class GenerateSolutionFile : DefaultTask() {
    @get:Input
    @get:Option(option = "day", description = "The day to generate a solution file for")
    abstract val input: Property<Int>

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    @TaskAction
    fun generateSolutionFile() {
        val day = input.get()
        val normalized = day.toString().padStart(2, '0')
        val file = outputDir.file("Day$normalized.kt").get().asFile
        if (file.exists()) {
            throw GradleException("Solution file exists at ${file.path}")
        }
        file.writeText(
            """
package aoc.solutions

class Day$normalized : Solution {
    /**
     * Solution for [day $day](https://adventofcode.com/2026/day/$day).
     *
     * Part One: ?
     * Part Two: ?
     */
    override fun solve(lines: List<String>): Pair<String, String> {
        TODO("solve")
    }
}
    """.trimIndent()
        )
    }
}
