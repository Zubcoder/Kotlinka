// Задача 44 «А в словах на М» — 6 декабря
// Шаблон: охранник w[0] + цикл в цикле

fun main() {
    val words = listOf("мама", "кот", "мак", "лапа")
    var total = 0
    for (w in words) {
        if (w[0] == 'м') {
            for (c in w) {
                if (c == 'а') {
                    total++
                }
            }
        }
    }
    println(total)
}
