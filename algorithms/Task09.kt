// Задача 9 «Тёплые и морозные» — 24 ноября
// Шаблон: два счётчика в одном цикле

fun main() {
    val temps = listOf(3, -1, 0, 5, -4, 2)
    var warm = 0                 // warm — тёплый; счётчик тёплых дней
    var frost = 0                // frost — мороз; счётчик морозных дней
    for (x in temps) {
        if (x > 0) {             // выше нуля?
            warm++               // ++ — плюс один
        }
        if (x < 0) {             // ниже нуля?
            frost++
        }
    }
    println(warm)
    println(frost)
}
