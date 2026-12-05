// Задача 10 «Копилка тепла» — 24 ноября
// Шаблон: копилка + if

fun main() {
    val temps = listOf(3, -1, 0, 5, -4, 2)
    var sum = 0                  // sum — сумма; копилка
    for (x in temps) {
        if (x > 0) {             // выше нуля?
            sum += x             // += — то же, что sum = sum + x
        }
    }
    println(sum)
}
