// Задача 41 «Все ли богаты на А?» — 5 декабря
// Шаблон: флажок «все» + цикл в цикле

fun main() {
    val words = listOf("мама", "кот", "лапа")
    var all = true
    for (w in words) {
        var a = 0
        for (c in w) {
            if (c == 'а') {
                a++
            }
        }
        if (a < 2) {
            all = false
        }
    }
    println(all)
}
