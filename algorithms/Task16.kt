// Задача 16 «Длиннее первого» — 28 ноября
// Шаблон: первый элемент + счётчик длин

fun main() {
    val words = listOf("кот", "слон", "ёж", "жираф", "лев")  // words — слова
    val first = words.first()          // first — первое; не меняется → val
    var count = 0                      // count — счётчик; меняется → var
    for (w in words) {                 // w (word) — слово
        if (w.length > first.length) { // длина слова > длины первого
            count++                    // счётчик +1
        }
    }
    println(count)
}
