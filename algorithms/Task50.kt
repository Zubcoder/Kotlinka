// Задача 50 «Анаграммы» — 6 декабря
// Шаблон: два блокнота mutableMapOf + сравнение ==

fun main() {
    val w1 = "кот"
    val w2 = "ток"
    val c1 = mutableMapOf<Char, Int>()
    val c2 = mutableMapOf<Char, Int>()
    for (c in w1) {
        c1[c] = c1.getOrDefault(c, 0) + 1
    }
    for (c in w2) {
        c2[c] = c2.getOrDefault(c, 0) + 1
    }
    println(c1 == c2)
}
