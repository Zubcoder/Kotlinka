// Задача 21 «Все ли слова длинные?» — 28 ноября
// Шаблон: флажок «все» + длина, <=

fun main() {
    val words = listOf("кот", "слон", "ёж", "жираф")  // words — слова
    var allLong = true           // allLong — все длинные (all — все, long — длинный)
    for (w in words) {
        if (w.length <= 2) {     // <= — меньше или равно: ловит и «ёж»
            allLong = false      // опустили флажок; else нет!
        }
    }
    println(allLong)
}
