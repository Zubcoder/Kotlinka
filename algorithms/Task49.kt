// Задача 49 «Самая частая буква» — 6 декабря
// Шаблон: блокнот mutableMapOf + чемпион (два отдельных цикла)

fun main() {
    val word = "барабан"
    val counts = mutableMapOf<Char, Int>()
    for (c in word) {
        counts[c] = counts.getOrDefault(c, 0) + 1
    }
    var best = 0
    var bestLetter = ' '
    for ((letter, n) in counts) {
        if (n > best) {
            best = n
            bestLetter = letter
        }
    }
    println(bestLetter)
}
