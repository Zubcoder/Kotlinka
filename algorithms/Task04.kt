// Задача 4 «Чётные» — 20 ноября
// Шаблон: остаток % и счётчик

fun main() {
    val nums = listOf(3, 8, 5, 6, 10)
    var count = 0               // count — счётчик
    for (x in nums) {
        if (x % 2 == 0) {       // чётное?
            count++             // да → +1
        }                       // закрыл if
    }                           // закрыл for
    println(count)
}
