// Задача 38 «Чемпион по А» — 3 декабря
// Шаблон: цикл в цикле + два рекорда

fun main() {
    val words = listOf("мама", "кот", "барабан", "лапа")
    var bestCount = 0             // рекорд: сколько а
    var bestWord = ""             // слово-чемпион
    for (w in words) {
        var a = 0                 // а в этом слове, заново
        for (c in w) {
            if (c == 'а') {
                a++
            }
        }
        if (a > bestCount) {      // оба рекорда — вместе
            bestCount = a
            bestWord = w
        }
    }
    println(bestWord)
}
