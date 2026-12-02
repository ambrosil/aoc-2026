import utils.println
import utils.readInput

fun main() {
    fun byFrequency(input: List<String>): List<String> =
        input.groupingBy { it }.eachCount()
            .entries.sortedBy { it.value }
            .map { it.key }

    fun List<String>.product(): Int = fold(1) { acc, key -> acc * key.toInt() }

    fun part1(input: List<String>): Int = byFrequency(input).takeLast(3).product()

    fun part2(input: List<String>): Int = byFrequency(input).take(3).product()

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
