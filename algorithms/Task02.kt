// Задача 2 «Рекорд» — 20 ноября
// Шаблон: переменная помнит лучшее

fun main() {
    val nums = listOf(3, 7, 2, 9, 4)   // nums — числа (карточки)
    var best = nums.first()            // best — лучшая: взял первую
    for (x in nums) {                  // показывают по одной
        if (x > best) { best = x }     // больше → меняю
    }
    println(best)                      // что в руке в конце
}
