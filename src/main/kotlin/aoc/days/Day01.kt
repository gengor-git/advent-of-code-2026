package aoc.days

import aoc.Day

/**
 * Day 1 — https://adventofcode.com/2026/day/1
 *
 * Placeholder implementation so the harness compiles and tests green from the start.
 * Replace part1/part2 with the real puzzle logic (see README: write the failing sample test first).
 */
class Day01 : Day {
    override val number = 1

    override fun part1(input: List<String>): Any = input.size

    override fun part2(input: List<String>): Any = input.sumOf { it.length }
}
