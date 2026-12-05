// Задача 13 «Копилка потеплений» — 25 ноября
// Шаблон: prev + копилка разниц

fun main() {
    val temps = listOf(3, 1, 4, 5, 2)
    var prev = temps.first()     // prev — вчера; меняется → var
    var sum = 0                  // sum — копилка
    for (x in temps) {
        if (x > prev) {          // теплее вчера?
            sum += x - prev      // кладём разницу: на сколько потеплело
        }
        prev = x                 // после if: каждый день
    }
    println(sum)
}
