import java.io.File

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
