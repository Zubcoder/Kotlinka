// Задача 1 «Камни и украшения» — 20 ноября
// Шаблон: счётчик + for + if + in

fun main() {
    val j = "ab"            // jewels — драгоценности
    val s = "aabbccd"       // stones — камни
    var count = 0           // 1. счётчик = 0
    for (c in s) {          // 2. для каждой буквы из s
        if (c in j) {       // 3. если она есть в j,
            count++         //    то счётчик + 1
        }
    }
    println(count)          // 4. напечатать
}
