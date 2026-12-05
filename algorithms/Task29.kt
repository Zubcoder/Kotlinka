// Задача 29 «К…А» — 29 ноября
// Шаблон: счётчик + && + последняя буква

fun main() {
    val words = listOf("кукла", "кот", "кошка", "сова")  // words — слова
    var count = 0
    for (w in words) {
        if (w[0] == 'к' && w[w.length - 1] == 'а') {  // на к И на а в конце
            count++
        }
    }
    println(count)
}
