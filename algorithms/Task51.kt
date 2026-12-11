// Задача 51 «Счётчик слов» — 11 декабря
// Шаблон: split(" ") + блокнот mutableMapOf<String, Int> + getOrDefault

fun main() {
    val text = "кот пёс кот кот мышь пёс"   // text = текст
    val words = text.split(" ")             // split = разрезать по пробелу
    val counts = mutableMapOf<String, Int>()
    for (w in words) {                      // w = word = слово
        counts[w] = counts.getOrDefault(w, 0) + 1
    }
    println(counts)
}
