// Задача 3 «Копилка» — 20 ноября
// Шаблон: копилка растёт на число

fun main() {
    val nums = listOf(3, 7, 2, 9, 4)
    var sum = 0              // sum — сумма (копилка)
    for (x in nums) {
        sum = sum + x        // или короче: sum += x
    }
    println(sum)
}
