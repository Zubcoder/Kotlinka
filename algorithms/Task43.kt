// Задача 43 «А и О поровну» — 5 декабря
// Шаблон: два счётчика внутри слова + ==

fun main() {
    val words = listOf("сова", "молоко", "мама", "вода")
    var count = 0
    for (w in words) {
        var a = 0
        var o = 0
        for (c in w) {
            if (c == 'а') {
                a++
            }
            if (c == 'о') {
                o++
            }
        }
        if (a == o) {
            count++
        }
    }
    println(count)
}
