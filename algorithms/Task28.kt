// Задача 28 «На К или на С» — 29 ноября
// Шаблон: счётчик + «или» ||

fun main() {
    val words = listOf("кот", "слон", "жираф", "сова")  // words — слова
    var count = 0
    for (w in words) {
        if (w[0] == 'к' || w[0] == 'с') {  // || — «или», две палочки
            count++
        }
    }
    println(count)
}
