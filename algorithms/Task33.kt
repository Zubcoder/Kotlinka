// Задача 33 «Во всех есть А?» — 30 ноября
// Шаблон: флажок «все» + 'а' !in w

fun main() {
    val words = listOf("мама", "лапа", "рыба")  // words — слова
    var ok = true                               // ok — окей, флажок
    for (w in words) {
        if ('а' !in w) {                        // !in — нет внутри
            ok = false                          // = кладёт значение
        }
    }
    println(ok)
}
