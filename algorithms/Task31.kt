// Задача 31 «Есть буква Р» — 29 ноября
// Шаблон: счётчик + 'р' in w

fun main() {
    val words = listOf("рыба", "кот", "жираф", "сыр")  // words — слова
    var count = 0
    for (w in words) {
        if ('р' in w) {          // in — «внутри»: есть ли р в слове
            count++
        }
    }
    println(count)
}
