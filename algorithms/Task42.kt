// Задача 42 «Есть ли богатое на О?» — 5 декабря
// Шаблон: флажок «хоть один» + цикл в цикле

fun main() {
    val words = listOf("кот", "молоко", "сова")
    var found = false
    for (w in words) {
        var o = 0
        for (c in w) {
            if (c == 'о') {
                o++
            }
        }
        if (o >= 3) {
            found = true
        }
    }
    println(found)
}
