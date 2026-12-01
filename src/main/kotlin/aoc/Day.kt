package aoc

/**
 * One Advent of Code day. Each part maps the puzzle input (one string per line)
 * to the answer — usually a number or a string.
 */
interface Day {
    val number: Int

    fun part1(input: List<String>): Any

    fun part2(input: List<String>): Any
}
