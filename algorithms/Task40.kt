// Задача 40 «Чемпион по А и О» — 5 декабря
// Шаблон: цикл в цикле + || + рекорд

fun main() {
    val words = listOf("мама", "молоко", "кот", "барабан")
    var bestCount = 0
    var bestWord = ""
    for (w in words) {
        var ao = 0                        // а или о в этом слове
        for (c in w) {
            if (c == 'а' || c == 'о') {   // || = или
                ao++
            }
        }
        if (ao > bestCount) {
            bestCount = ao
            bestWord = w
        }
    }
    println(bestWord)
}
