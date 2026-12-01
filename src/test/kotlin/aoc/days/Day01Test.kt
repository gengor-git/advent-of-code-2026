package aoc.days

import aoc.Inputs
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Day 1 tests. TDD: put the sample input from the puzzle page into
 * `src/test/resources/samples/day01.txt`, assert the published sample answers here
 * (the test fails), then implement `Day01` until it passes.
 */
class Day01Test {

    private val sample = Inputs.sample(1)

    @Test
    fun `part 1 sample`() {
        assertEquals(186276, Day01().part1(sample))
    }

    @Test
    fun `part 2 sample`() {
        assertEquals(193050, Day01().part2(sample))
    }
}
