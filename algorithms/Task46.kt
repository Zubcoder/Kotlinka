// Задача 46 «Взрослые коты» — 6 декабря
// Шаблон: Map + счётчик, for ((name, age) in ages)

fun main() {
    val ages = mapOf("Ян" to 3, "Мурка" to 5, "Барсик" to 2, "Пушок" to 1)
    var count = 0
    for ((_, age) in ages) {
        if (age >= 3) {
            count++
        }
    }
    println(count)
}
