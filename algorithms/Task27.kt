// Задача 27 «Длинные на К» — 29 ноября
// Шаблон: счётчик + два условия &&

fun main() {
    val words = listOf("кот", "кенгуру", "слон", "кукла")  // words — слова
    var count = 0
    for (w in words) {
        if (w[0] == 'к' && w.length > 3) {  // && — «и», два знака
            count++
        }
    }
    println(count)
}
