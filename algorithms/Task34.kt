// Задача 34 «Длинное с Р» — 30 ноября
// Шаблон: флажок «хоть один» + 'р' in w && длина

fun main() {
    val words = listOf("сыр", "мир", "трактор")  // words — слова
    var found = false                            // found — найдено, флажок
    for (w in words) {
        if ('р' in w && w.length > 3) {          // обе части должны быть да
            found = true
        }
    }
    println(found)
}
