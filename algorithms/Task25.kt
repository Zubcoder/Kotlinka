// Задача 25 «Слова на А в конце» — 28 ноября
// Шаблон: счётчик + последняя буква w[w.length - 1]

fun main() {
    val words = listOf("рыба", "кот", "сова")  // words — слова
    var count = 0                     // count — счётчик
    for (w in words) {
        if (w[w.length - 1] == 'а') { // последняя буква
            count++
        }
    }
    println(count)
}
