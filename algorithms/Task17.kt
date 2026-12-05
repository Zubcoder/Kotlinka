// Задача 17 «Всего букв» — 28 ноября
// Шаблон: копилка длин: sum += w.length

fun main() {
    val words = listOf("кот", "слон", "ёж", "жираф")  // words — слова
    var sum = 0                // sum — сумма (копилка); меняется → var
    for (w in words) {         // w (word) — слово
        sum += w.length        // += прибавляет к тому, что лежит
    }
    println(sum)
}
