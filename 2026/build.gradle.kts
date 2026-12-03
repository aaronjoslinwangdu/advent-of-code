plugins { 
  kotlin("jvm") version "2.2.0" 
  application
}

repositories { 
  mavenCentral() 
}

kotlin {
  jvmToolchain(24)
}

application {
  mainClass = "aoc.MainKt"
}

tasks.named<JavaExec>("run") {
  standardInput = System.`in`
}

tasks.register<GenerateSolutionFile>("gen") {
  outputDir = layout.projectDirectory.dir("src/main/kotlin/aoc/solutions")
}
