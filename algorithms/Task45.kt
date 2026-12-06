// Задача 45 «Богатые на А среди М» — 6 декабря
// Шаблон: охранник w[0] + счётчик слова + общий счётчик

fun main() {
    val words = listOf("мама", "мак", "лапа", "малина")
    var count = 0
    for (w in words) {
        if (w[0] == 'м') {
            var a = 0
            for (c in w) {
                if (c == 'а') {
                    a++
                }
            }
            if (a >= 2) {
                count++
            }
        }
    }
    println(count)
}
