// Задача 30 «Самое длинное на К» — 29 ноября
// Шаблон: рекорд + условие &&

fun main() {
    val words = listOf("кот", "жираф", "кенгуру", "кукла")  // words — слова
    var best = ""                                         // best — лучший (рекорд)
    for (w in words) {
        if (w[0] == 'к' && w.length > best.length) {      // длину сравниваем с длиной
            best = w                                      // = заменяет рекорд
        }
    }
    println(best)
}
