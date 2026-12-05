// Задача 24 «Все ли слова на К?» — 28 ноября
// Шаблон: флажок «все» + w[0] != 'к'

fun main() {
    val words = listOf("кот", "кит", "слон")  // words — слова
    var allK = true              // allK — все на К; меняется → var
    for (w in words) {
        if (w[0] != 'к') {       // != — не равно?
            allK = false
        }
    }
    println(allK)
}
