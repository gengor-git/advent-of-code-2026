# AGENTS.md — Advent of Code 2026 (Kotlin)

## Stack & commands

- Kotlin 2.4.21, JVM toolchain 25, Gradle 9.9.3 via the committed wrapper. Always use
  `./gradlew ...` (no system gradle/kotlinc).
- Tests are JUnit 5. Run all: `./gradlew test`. Run one day: `./gradlew test --tests "aoc.days.DayNNTest"`.
  Run a day on its real input: `./gradlew run --args="NN"` (no args = all registered days).
- Environment is the Dev Container in `.devcontainer/devcontainer.json` (Temurin 25).
  Don't install tools ad hoc; change the devcontainer instead.

## Layout & conventions

- One class per day: `src/main/kotlin/aoc/days/DayNN.kt` implementing `aoc.Day`
  (`part1`/`part2` take `List<String>`, return the answer as `Any` — usually `Long`/`Int`/`String`).
  Register each new day in `aoc/days/days.kt`.
- Real puzzle inputs: `src/main/resources/inputs/dayNN.txt` — git-ignored, **never commit them**.
- Sample inputs: `src/test/resources/samples/dayNN.txt` — committed, loaded with `Inputs.sample(N)`.
- Tests: `src/test/kotlin/aoc/days/DayNNTest.kt`, one test per part asserting the sample
  answers published on the puzzle page. File names use zero-padded two-digit day numbers.

## TDD workflow (required for every day)

1. Add the day's sample file and write `DayNNTest` with the published expected answers — it must fail first.
2. Implement `DayNN` minimally until the sample tests pass.
3. Only then run the real input via `./gradlew run --args="NN"`.
4. Never weaken, delete, or special-case a failing assertion to make the build green.

## Style

- Packages `aoc` / `aoc.days`; keep diffs minimal and match existing style.
- Don't add dependencies or plugins unless the task needs them.
