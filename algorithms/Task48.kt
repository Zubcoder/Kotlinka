// Задача 48 «Счётчик букв» — 6 декабря
// Шаблон: mutableMapOf + getOrDefault

fun main() {
    val word = "мама"
    val counts = mutableMapOf<Char, Int>()
    for (c in word) {
        counts[c] = counts.getOrDefault(c, 0) + 1
    }
    println(counts)
}
