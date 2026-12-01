package aoc.days

import aoc.Day

/** Registry of all implemented days. Add each new `DayNN` here. */
fun days(): List<Day> = listOf(
    Day01(),
)

fun day(number: Int): Day =
    days().firstOrNull { it.number == number }
        ?: error("Day $number is not implemented yet")
