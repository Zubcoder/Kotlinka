// Задача 39 «А против О» — 3 декабря
// Шаблон: два счётчика внутри слова

fun main() {
    val words = listOf("мама", "молоко", "сова", "рыба")
    var count = 0
    for (w in words) {
        var a = 0                 // а в этом слове
        var o = 0                 // о в этом слове
        for (c in w) {
            if (c == 'а') {       // русская а
                a++
            }
            if (c == 'о') {       // русская о
                o++
            }
        }
        if (a > o) {
            count++
        }
    }
    println(count)
}
