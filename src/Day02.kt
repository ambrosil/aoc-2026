import utils.println
import utils.readInput

fun main() {
    val colors = "roygbv"

    fun steps(from: Int, to: Int): Int = (to - from - 1).mod(colors.length) + 1

    fun distance(program: String): Int {
        var position = 0
        return program.sumOf { color ->
            val target = colors.indexOf(color)
            steps(position, target).also { position = target }
        }
    }

    fun rearranged(program: String): String {
        val counts = IntArray(colors.length).also { c -> program.forEach { c[colors.indexOf(it)]++ } }
        var position = 0
        return buildString {
            repeat(program.length) {
                val target = colors.indices.filter { counts[it] > 0 }.maxBy { steps(position, it) }
                counts[target]--
                append(colors[target])
                position = target
            }
        }
    }

    fun program(input: List<String>): String = input.joinToString("").filter { it in colors }

    fun part1(input: List<String>): Int = distance(program(input))

    fun part2(input: List<String>): Int = distance(rearranged(program(input)))

    check(distance("obbvb") == 16)
    check(distance("roygbv") == 11)
    check(distance("vbgyor") == 30)
    check(distance("vvvvvv") == 35)

    check(rearranged("rybryb") == "rrbbyy")
    check(distance(rearranged("rybryb")) == 32)
    check(rearranged("vrvbvg") == "rvvvbg")
    check(distance(rearranged("vrvbvg")) == 33)
    check(distance(rearranged("groovyyoyo")) == 55)
    check(distance(rearranged("roygbvroygbvroygbv")) == 103)

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
