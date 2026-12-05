// Задача 20 «Есть ли длинное слово?» — 28 ноября
// Шаблон: флажок «хоть один» + длина

fun main() {
    val words = listOf("кот", "слон", "ёж", "жираф")  // words — слова
    var found = false            // found — найдено (флажок); меняется → var
    for (w in words) {
        if (w.length > 4) {      // длину сравниваем с числом
            found = true         // подняли флажок; else нет!
        }
    }
    println(found)
}
