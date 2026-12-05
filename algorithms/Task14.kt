// Задача 14 «Самое сильное потепление» — 26 ноября
// Шаблон: prev + рекорд разниц

fun main() {
    val temps = listOf(2, 3, 1, 6, 7)
    var prev = temps.first()     // prev — вчера; меняется → var
    var best = 0                 // best — лучший (рекорд); меняется → var
    for (x in temps) {
        if (x - prev > best) {   // шаг длиннее рекорда?
            best = x - prev      // заменяем рекорд (=, а не +=)
        }
        prev = x                 // после if: каждый день
    }
    println(best)
}
