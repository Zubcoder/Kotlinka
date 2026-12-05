// Задача 7 «Самый холодный день» — 22 ноября
// Шаблон: минимум — перевёртыш Рекорда

fun main() {
    val temps = listOf(3, 5, -2, 4, 1)
    var cold = temps.first()     // cold — холод; в руке первый день
    for (x in temps) {           // из списка temps, а не из cold
        if (x < cold) {          // холоднее, чем в руке?
            cold = x             // новую карточку — в руку
        }
    }
    println(cold)
}
