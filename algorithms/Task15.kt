// Задача 15 «Самое длинное слово» — 28 ноября
// Шаблон: рекорд для слов: w.length

fun main() {
    val words = listOf("кот", "слон", "жираф", "ёж")  // words — слова; слова в кавычках " "
    var best = words.first()          // best — рекорд; меняется → var
    for (w in words) {                // w (word) — слово
        if (w.length > best.length) { // число с числом: длина слова > длины рекорда
            best = w                  // в рекорд кладём само слово
        }
    }
    println(best)
}
