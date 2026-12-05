// Задача 26 «Первая = последняя» — 28 ноября
// Шаблон: флажок «хоть один» + w[0] == w[w.length - 1]

fun main() {
    val words = listOf("кот", "шалаш", "слон")  // words — слова
    var same = false                    // same — одинаковые
    for (w in words) {
        if (w[0] == w[w.length - 1]) {  // первая == последняя?
            same = true
        }
    }
    println(same)
}
