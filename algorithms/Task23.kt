// Задача 23 «Есть ли слово на К?» — 28 ноября
// Шаблон: флажок «хоть один» + w[0]

fun main() {
    val words = listOf("слон", "кит", "жираф")  // words — слова
    var found = false            // found — найдено; меняется → var
    for (w in words) {
        if (w[0] == 'к') {       // == спрашивает
            found = true         // = кладёт
        }
    }
    println(found)
}
