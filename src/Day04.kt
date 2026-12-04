import utils.println
import utils.readInput

fun main() {
    // shortest period p such that every known color agrees within each residue class mod p
    fun shortest(code: String): Int {
        for (p in 1..code.length) {
            val pattern = CharArray(p) { '?' }
            var ok = true
            for (i in code.indices) {
                val ch = code[i]
                if (ch == '?') continue
                val k = i % p
                if (pattern[k] == '?') pattern[k] = ch
                else if (pattern[k] != ch) { ok = false; break }
            }
            if (ok) return p
        }
        return code.length
    }

    fun part1(input: List<String>): Int =
        input.filter { it.isNotBlank() }.sumOf { shortest(it.trim()) }

    fun part2(input: List<String>): Int =
        shortest(input.joinToString("") { it.trim() })

    check(part1(listOf("rgbrgbrgbr", "?rv", "o??v???y", "??bg?v??", "??b?????", "???")) == 16)

    check(part2(listOf("rro??", "?g", "?g???", "??r?????", "??g?", "??", "yy?v?o", "???v", "b?g??", "?y??v?or", "????r?o", "??", "?????", "?r??v?r")) == 16)

    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}
