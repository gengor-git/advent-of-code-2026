# Advent of Code 2026 — Kotlin

Personal solutions for [Advent of Code 2026](https://adventofcode.com/2026) in Kotlin,
developed test-first (TDD) inside a Dev Container.

## Stack

- Kotlin 2.4.21 on JVM 25, built with Gradle 9.9.3 (wrapper committed — no system Gradle needed)
- JUnit 5 (Jupiter) for tests
- Dev Container: Temurin JDK 25 image + VS Code extensions (official Kotlin LSP by JetBrains,
  Gradle/Java tooling by Microsoft) — see `.devcontainer/devcontainer.json`

## Getting started

1. Open this folder in VS Code with the **Dev Containers** extension installed.
2. Command Palette → **Dev Containers: Reopen in Container**. The first build takes a few
   minutes; `postCreateCommand` downloads Gradle and warms the dependency cache.
3. Verify the setup: `./gradlew test` → green.

Without VS Code, any machine with a JDK 25 works too — `./gradlew` bootstraps everything.

## Daily workflow (TDD)

Each day N ([https://adventofcode.com/2026/day/N](https://adventofcode.com/2026/day/N)) has two
parts and publishes a small **sample input** with the expected sample answers.

1. Save the sample input as `src/test/resources/samples/dayNN.txt` (zero-padded: `day01.txt`).
2. Create `src/test/kotlin/aoc/days/DayNNTest.kt` asserting the published sample answers for
   part 1 and part 2. Run it — it must **fail** (red).
3. Create `src/main/kotlin/aoc/days/DayNN.kt` implementing `aoc.Day`, and register it in
   `aoc/days/days.kt`. Implement until the test is green.
4. Save your personal puzzle input as `src/main/resources/inputs/dayNN.txt`
   (git-ignored on purpose) and run it: `./gradlew run --args="NN"`.

## Commands

| Task | Command |
|---|---|
| Run all tests | `./gradlew test` |
| Run one day's tests | `./gradlew test --tests "aoc.days.Day03Test"` |
| Run one day on the real input | `./gradlew run --args="3"` |
| Run all implemented days | `./gradlew run` |
| Full build | `./gradlew build` |

## Layout

```
.devcontainer/devcontainer.json     container image, features, VS Code extensions
build.gradle.kts / settings.gradle.kts / gradle.properties / gradlew   Gradle + Kotlin build
src/main/kotlin/aoc/Day.kt          interface: one day, part1 + part2
src/main/kotlin/aoc/Inputs.kt       classpath loader for puzzle/sample inputs
src/main/kotlin/aoc/Main.kt         CLI runner (./gradlew run --args="NN")
src/main/kotlin/aoc/days/DayNN.kt   one class per day, registered in days.kt
src/main/resources/inputs/dayNN.txt real puzzle inputs (git-ignored)
src/test/kotlin/aoc/days/DayNNTest.kt  one test class per day (sample answers)
src/test/resources/samples/dayNN.txt   sample inputs (committed)
```

Answers are returned as `Any` (`Long`, `Int`, `String`, ...) since each puzzle ends in a
calculated number or string.
