// Задача 12 «Потепления» — 25 ноября
// Шаблон: движущаяся рука prev + счётчик

fun main() {
    val temps = listOf(3, 1, 4, 5, 2)
    var prev = temps.first()     // prev (previous) — вчера; меняется → var
    var count = 0                // count — счётчик потеплений
    for (x in temps) {
        if (x > prev) {          // теплее вчера?
            count++
        }
        prev = x                 // после if: рука двигается КАЖДЫЙ день
    }
    println(count)
}
