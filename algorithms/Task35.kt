// Задача 35 «Сколько букв Р?» — 30 ноября
// Шаблон: счётчик + for (c in word) + c == 'р'

fun main() {
    val word = "трактор"      // word — слово
    var count = 0
    for (c in word) {         // c — char, одна буква
        if (c == 'р') {       // == спрашивает «равна?»
            count++
        }
    }
    println(count)
}
