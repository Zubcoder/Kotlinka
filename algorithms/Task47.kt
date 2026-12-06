// Задача 47 «Самый старший кот» — 6 декабря
// Шаблон: Map + рекорд с именем (best + bestName)

fun main() {
    val ages = mapOf("Ян" to 3, "Мурка" to 5, "Барсик" to 2, "Пушок" to 5)
    var best = 0
    var bestName = ""
    for ((name, age) in ages) {
        if (age > best) {
            best = age
            bestName = name
        }
    }
    println(bestName)
}
