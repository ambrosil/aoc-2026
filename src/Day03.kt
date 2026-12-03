import utils.println
import utils.readInput

fun main() {
    fun part1(input: List<String>): Int {
        val grid = input.filter { it.isNotBlank() }
        var count = 0
        for (r in grid.indices) {
            val row = grid[r]
            for (c1 in row.indices) {
                if (row[c1] != '#') continue
                for (c2 in c1 + 1 until row.length) {
                    if (row[c2] != '#') continue
                    val d = c2 - c1
                    val below = grid.getOrNull(r + d) ?: break
                    if (c2 < below.length && below[c1] == '#' && below[c2] == '#') count++
                }
            }
        }
        return count
    }

    fun part2(input: List<String>): Int {
        val grid = input.filter { it.isNotBlank() }
        val h = grid.size
        val w = grid.maxOf { it.length }
        fun tree(x: Int, y: Int) = x in 0 until w && y in 0 until h && x < grid[y].length && grid[y][x] == '#'
        var count = 0
        for (y in 0 until h) for (x in 0 until w) {
            if (!tree(x, y)) continue
            // edge vector (dx, dy) with dx > 0, dy >= 0: each square counted exactly once
            for (dx in 1 until w + h) for (dy in 0 until w + h) {
                if (tree(x + dx, y + dy) && tree(x - dy, y + dx) && tree(x + dx - dy, y + dy + dx)) count++
            }
        }
        return count
    }

    check(part1(List(5) { "#####" }) == 30)
    check(part2(List(7) { "#######" }) == 196)
    check(part2(listOf("#.###", ".##.#", "##.##", ".#.#.", ".##.#")) == 5)

    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
