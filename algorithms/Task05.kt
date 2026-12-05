// Задача 5 «Был ли мороз?» — 21 ноября
// Шаблон: флажок true/false

fun main() {
    val temps = listOf(3, 5, -2, 4, 1)  // temps — температуры
    var frost = false                   // frost — мороз; false — «нет»
    for (x in temps) {
        if (x < 0) {                    // ниже нуля?
            frost = true                // поднять флажок; true — «да»
        }
    }
    println(frost)
}
