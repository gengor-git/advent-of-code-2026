package aoc

import aoc.days.day

/**
 * CLI runner: `./gradlew run --args="3"` runs day 3 against its real puzzle input.
 * Without arguments it runs all registered days.
 */
fun main(args: Array<String>) {
    val numbers = args.mapNotNull { it.toIntOrNull() }
    val days = if (numbers.isEmpty()) aoc.days.days().map { it.number } else numbers

    for (n in days) {
        val d = day(n)
        val input = Inputs.puzzle(n)
        val label = "Day ${n.toString().padStart(2, '0')}"
        println("$label part 1: ${d.part1(input)}")
        println("$label part 2: ${d.part2(input)}")
    }
}
