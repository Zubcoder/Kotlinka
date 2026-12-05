// Задача 8 «Размах температур» — 23 ноября
// Шаблон: две руки: максимум + минимум

fun main() {
    val temps = listOf(3, 5, -2, 4, 1)
    var hot = temps.first()      // hot — жарко; тёплая рука
    var cold = temps.first()     // cold — холод; холодная рука
    for (x in temps) {
        if (x > hot) {           // теплее тёплой руки?
            hot = x
        }
        if (x < cold) {          // холоднее холодной руки?
            cold = x
        }
    }
    println(hot - cold)          // размах
}
