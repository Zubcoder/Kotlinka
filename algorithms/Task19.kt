// Задача 19 «Самое короткое слово» — 28 ноября
// Шаблон: рекорд-минимум длин: <

fun main() {
    val words = listOf("кот", "слон", "ёж", "жираф")  // words — слова
    var best = words.first()          // best — рекорд; меняется → var
    for (w in words) {
        if (w.length < best.length) { // < — меньше: ищем короче
            best = w                  // храним само слово
        }
    }
    println(best)
}
