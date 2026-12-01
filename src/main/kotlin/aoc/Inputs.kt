package aoc

/**
 * Loads input files from the classpath.
 *
 * Real puzzle inputs live in `src/main/resources/inputs/dayNN.txt` (git-ignored).
 * Sample inputs from the puzzle page live in `src/test/resources/samples/dayNN.txt`.
 */
object Inputs {

    fun puzzle(day: Int): List<String> = readResource("/inputs/${fileName(day)}")

    fun sample(day: Int): List<String> = readResource("/samples/${fileName(day)}")

    private fun fileName(day: Int) = "day${day.toString().padStart(2, '0')}.txt"

    private fun readResource(path: String): List<String> =
        requireNotNull(Inputs::class.java.getResourceAsStream(path)) { "Missing classpath resource: $path" }
            .bufferedReader()
            .use { it.readLines() }
}
