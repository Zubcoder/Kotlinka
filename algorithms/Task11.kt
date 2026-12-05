// Задача 11 «Теплее первого дня» — 25 ноября
// Шаблон: эталон first() + счётчик

fun main() {
    val temps = listOf(2, 5, -1, 2, 7, 3)
    val first = temps.first()    // first() — первый элемент; эталон не меняется → val
    var count = 0                // count — счётчик
    for (x in temps) {
        if (x > first) {         // теплее эталона?
            count++
        }
    }
    println(count)
}
