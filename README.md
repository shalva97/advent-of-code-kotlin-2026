# Day 1

```kotlin
fun main() {
    File("/Users/Giorgi_Shalvashvili/IdeaProjects/untitled/src/input")
        .readLines()
        .map { it.toInt() }.fold(
            mutableMapOf<Int, Int>(), operation = { acc, value ->
                acc[value] = acc.getOrDefault(value, 0) + 1
                acc
            })
        .toList()
        .sortedBy { it.second }
        .take(3)
        .map { it.first }
        .reduce { acc, pair -> acc * pair }
        .println()
}
```

# Day 2

```kotlin
val map = "roygbv".repeat(1000)
val program = "yyyyrooroogoyorgvgggvryrrrgoggrrgrrgvrgr..."

fun main() {
    var currentPosition = 0
    program.forEach {
        currentPosition = map.indexOf(it, currentPosition + 1)
    }
    println(currentPosition)

}

fun main2() {
    program.length.times(6).minus(5)
        .println()
}

```

# advent-of-code-kotlin-2026

Welcome to the Advent of Code[^aoc] Kotlin project created by [shalva97][github] using the [Advent of Code Kotlin Template][template] delivered by JetBrains.

In this repository, shalva97 is about to provide solutions for the puzzles using [Kotlin][kotlin] language.

If you're stuck with Kotlin-specific questions or anything related to this template, check out the following resources:

- [Kotlin docs][docs]
- [Kotlin Slack][slack]
- Template [issue tracker][issues]


[^aoc]:
    [Advent of Code][aoc] – An annual event of Christmas-oriented programming challenges started December 2015.
    Every year since then, beginning on the first day of December, a programming puzzle is published every day for twenty-five days.
    You can solve the puzzle and provide an answer using the language of your choice.

[aoc]: https://adventofcode.com
[docs]: https://kotlinlang.org/docs/home.html
[github]: https://github.com/shalva97
[issues]: https://github.com/kotlin-hands-on/advent-of-code-kotlin-template/issues
[kotlin]: https://kotlinlang.org
[slack]: https://surveys.jetbrains.com/s3/kotlin-slack-sign-up
[template]: https://github.com/kotlin-hands-on/advent-of-code-kotlin-template
