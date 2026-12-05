// Задача 32 «Без буквы А» — 29 ноября
// Шаблон: счётчик + 'а' !in w

fun main() {
    val words = listOf("кот", "рыба", "сыр", "жираф")  // words — слова
    var count = 0
    for (w in words) {
        if ('а' !in w) {         // !in — «не внутри»: нет ли а в слове
            count++
        }
    }
    println(count)
}
