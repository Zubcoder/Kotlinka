# Kotlinka

Котлинка — мой путь в Kotlin: решения задач по шагам.

Учу Kotlin с нуля, чтобы перейти в мобильную разработку. В коде оставляю комментарии с переводом английских слов.

## Решения

| Задача | Файл | Что использовано |
|---|---|---|
| Средний балл из диплома | [src/AverageGrade.kt](src/AverageGrade.kt) | `listOf`, `for`, копилка, `toDouble()`, `format` |
| Палиндром | [src/Palindrome.kt](src/Palindrome.kt) | строки, индексы, `length - 1`, `downTo`, функция `Boolean`, `return`, `lowercase()` |
| Списки: сколько палиндромов | [src/Lists.kt](src/Lists.kt) | `listOf`, `size`, `size - 1`, `for (w in words)`, счётчик `count`, `if` + своя функция |
| Изменяемые списки: собрать положительные | [src/MutableLists.kt](src/MutableLists.kt) | `mutableListOf`, `add`, `remove`, `sum()`, `max()`, `min()`, пустой список `<Int>` |
| Морозные дни (сам, без пропусков) | [src/Frost.kt](src/Frost.kt) | фильтр `n < 0`, `mutableListOf<Int>()`, `add`, `size`, `min()` |
| when: оценки, погода, цвет кодпичика | [src/When.kt](src/When.kt) | `when (x)`, `1, 2 ->`, `when` с условиями, порядок строк, `else` |
| Map: словарик и цвета кодпичиков | [src/Map.kt](src/Map.kt) | `mapOf`, `to`, поиск по ключу, `null`, `?:`, `mutableMapOf`, добавить/заменить, `in` |
| Классы и null: коты, кодпичики, уроки | [src/Classes.kt](src/Classes.kt) | `data class`, точка `.name`, список объектов, `Boolean`-свойство, `String?`/`Int?`, `?:` в `${}` |
| Лямбды: числа, коты, кодпичики, уроки | [src/Lambdas.kt](src/Lambdas.kt) | `{ }`, `it`, `n ->`, `filter`, `forEach`, `map`, `count`, `sumOf`, цепочка `filter { }.map { }`, среднее `sumOf / size` |
| Сортировка: коты и уроки | [src/Sorting.kt](src/Sorting.kt) | `sortedBy`, `sortedByDescending`, по алфавиту, цепочка `filter`→`sortedBy`→`map`, `first()`, устойчивая сортировка |
| O(n): сколько шагов | [src/BigO.kt](src/BigO.kt) | O(1), O(n), O(n²): один цикл, цикл в цикле, `first()`; лимит времени на Контесте (TL) |
| **Мини-проект «AI Фармацевт»** | [pharmacist/](pharmacist/) | аптечка: `data class`, функции, `filter`, `sortedBy`, `removeAll`, `Map`, квоты Free/PRO |

## Алгоритмы: задачи по шаблонам

Решал по шагам: руками в таблице → по-русски → код → 5 тестов. Каждый файл запускается отдельно.

| № | Задача | Шаблон |
|---|---|---|
| 1 | [Камни и украшения](algorithms/Task01.kt) | счётчик + for + if + in |
| 2 | [Рекорд](algorithms/Task02.kt) | переменная помнит лучшее |
| 3 | [Копилка](algorithms/Task03.kt) | копилка растёт на число |
| 4 | [Чётные](algorithms/Task04.kt) | остаток % и счётчик |
| 5 | [Был ли мороз?](algorithms/Task05.kt) | флажок true/false |
| 6 | [Все ли дни тёплые?](algorithms/Task06.kt) | флажок-перевёртыш, <= |
| 7 | [Самый холодный день](algorithms/Task07.kt) | минимум — перевёртыш Рекорда |
| 8 | [Размах температур](algorithms/Task08.kt) | две руки: максимум + минимум |
| 9 | [Тёплые и морозные](algorithms/Task09.kt) | два счётчика в одном цикле |
| 10 | [Копилка тепла](algorithms/Task10.kt) | копилка + if |
| 11 | [Теплее первого дня](algorithms/Task11.kt) | эталон first() + счётчик |
| 12 | [Потепления](algorithms/Task12.kt) | движущаяся рука prev + счётчик |
| 13 | [Копилка потеплений](algorithms/Task13.kt) | prev + копилка разниц |
| 14 | [Самое сильное потепление](algorithms/Task14.kt) | prev + рекорд разниц |
| 15 | [Самое длинное слово](algorithms/Task15.kt) | рекорд для слов: w.length |
| 16 | [Длиннее первого](algorithms/Task16.kt) | первый элемент + счётчик длин |
| 17 | [Всего букв](algorithms/Task17.kt) | копилка длин: sum += w.length |
| 18 | [Буквы длинных слов](algorithms/Task18.kt) | копилка длин + охранник if |
| 19 | [Самое короткое слово](algorithms/Task19.kt) | рекорд-минимум длин: < |
| 20 | [Есть ли длинное слово?](algorithms/Task20.kt) | флажок «хоть один» + длина |
| 21 | [Все ли слова длинные?](algorithms/Task21.kt) | флажок «все» + длина, <= |
| 22 | [Слова на букву К](algorithms/Task22.kt) | счётчик + первая буква w[0] == 'к' |
| 23 | [Есть ли слово на К?](algorithms/Task23.kt) | флажок «хоть один» + w[0] |
| 24 | [Все ли слова на К?](algorithms/Task24.kt) | флажок «все» + w[0] != 'к' |
| 25 | [Слова на А в конце](algorithms/Task25.kt) | счётчик + последняя буква w[w.length - 1] |
| 26 | [Первая = последняя](algorithms/Task26.kt) | флажок «хоть один» + w[0] == w[w.length - 1] |
| 27 | [Длинные на К](algorithms/Task27.kt) | счётчик + два условия && |
| 28 | [На К или на С](algorithms/Task28.kt) | счётчик + «или» \|\| |
| 29 | [К…А](algorithms/Task29.kt) | счётчик + && + последняя буква |
| 30 | [Самое длинное на К](algorithms/Task30.kt) | рекорд + условие && |
| 31 | [Есть буква Р](algorithms/Task31.kt) | счётчик + 'р' in w |
| 32 | [Без буквы А](algorithms/Task32.kt) | счётчик + 'а' !in w |
| 33 | [Во всех есть А?](algorithms/Task33.kt) | флажок «все» + 'а' !in w |
| 34 | [Длинное с Р](algorithms/Task34.kt) | флажок «хоть один» + 'р' in w && длина |
| 35 | [Сколько букв Р?](algorithms/Task35.kt) | счётчик + for (c in word) + c == 'р' |
| 36 | [Все буквы А в списке](algorithms/Task36.kt) | счётчик + цикл в цикле |
| 37 | [Много А](algorithms/Task37.kt) | цикл в цикле + два счётчика |
| 38 | [Чемпион по А](algorithms/Task38.kt) | цикл в цикле + два рекорда |
| 39 | [А против О](algorithms/Task39.kt) | два счётчика внутри слова |
| 40 | [Чемпион по А и О](algorithms/Task40.kt) | цикл в цикле + \|\| + рекорд |
| 41 | [Все ли богаты на А?](algorithms/Task41.kt) | флажок «все» + цикл в цикле |
| 42 | [Есть ли богатое на О?](algorithms/Task42.kt) | флажок «хоть один» + цикл в цикле |
| 43 | [А и О поровну](algorithms/Task43.kt) | два счётчика внутри слова + == |
| 44 | [А в словах на М](algorithms/Task44.kt) | охранник w[0] + цикл в цикле |
| 45 | [Богатые на А среди М](algorithms/Task45.kt) | охранник + счётчик слова + общий счётчик |
| 46 | [Взрослые коты](algorithms/Task46.kt) | Map + счётчик |
| 47 | [Самый старший кот](algorithms/Task47.kt) | Map + рекорд с именем |
| 48 | [Счётчик букв](algorithms/Task48.kt) | mutableMapOf + getOrDefault |
| 49 | [Самая частая буква](algorithms/Task49.kt) | блокнот + чемпион |
| 50 | [Анаграммы](algorithms/Task50.kt) | два блокнота + == |
| 51 | [Счётчик слов](algorithms/Task51.kt) | split + блокнот слов |

## Как запустить

Скопировать код из файла в [Kotlin Playground](https://play.kotlinlang.org) и нажать ▶.
