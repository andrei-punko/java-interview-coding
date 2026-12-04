# Quick list of coding interview tasks

Task → solution → video index. Every task below is covered by at least one implementation (in some cases via a closely related task).

| # | Задача | Решение | Видео |
|---|--------|---------|-------|
| 1 | Факториал (с кэшем) | [`FactorialUsingLoopWithCache`](../src/main/java/by/andd3dfx/numeric/factorial/FactorialUsingLoopWithCache.java), [`FactorialUsingRecursionWithCache`](../src/main/java/by/andd3dfx/numeric/factorial/FactorialUsingRecursionWithCache.java) | [video](https://youtu.be/HZrTppQjXVs) |
| 2 | Числа Фибоначчи (с кэшем) | [`Fibonacci`](../src/main/java/by/andd3dfx/numeric/Fibonacci.java) | [video](https://youtu.be/S5rfbd8JkWw) |
| 3 | Обратить односвязный список | [`ReverseLinkedList`](../src/main/java/by/andd3dfx/collections/ReverseLinkedList.java) | [video](https://youtu.be/iEKdRgKNurg) |
| 4 | Определить факт наличия цикла в односвязном списке | [`LoopInLinkedList`](../src/main/java/by/andd3dfx/collections/LoopInLinkedList.java) | [video](https://youtu.be/5IcvvtfLGvM) |
| 5 | Бинарное дерево — обойти и вывести на печать все элементы (несколько способов) | [`BinaryTreeWalking`](../src/main/java/by/andd3dfx/tree/BinaryTreeWalking.java) | [video](https://youtu.be/cEd6CPAp90I) |
| 6 | Обращение цифр числа | [`ReverseDigitsOrder`](../src/main/java/by/andd3dfx/numeric/ReverseDigitsOrder.java) | [video](https://youtu.be/w3C4L7GxD7M) |
| 7 | Reverse given string of characters | [`ReverseString`](../src/main/java/by/andd3dfx/string/ReverseString.java) | [video](https://youtu.be/BaFfp9zV6CM) |
| 8 | Написать код, который уронит JVM | [`CrashJvmBecauseOfOutOfMemory`](../src/main/java/by/andd3dfx/jvm/CrashJvmBecauseOfOutOfMemory.java), [`CrashJvmBecauseOfStackOverflow`](../src/main/java/by/andd3dfx/jvm/CrashJvmBecauseOfStackOverflow.java) | [video](https://youtu.be/FTR-_QqcH-I) |
| 9 | Ханойские башни | [`HanoiTowers`](../src/main/java/by/andd3dfx/recursion/HanoiTowers.java) | [video](https://youtu.be/8fkHg9JKKmg) |
| 10 | Сделать несколько (2/3) параллельных запросов в разные системы | [`HowToStartMultipleTasks`](../src/main/java/by/andd3dfx/multithreading/HowToStartMultipleTasks.java) | [video](https://youtu.be/jPCnLumA4x8) |
| 11 | Iterator, который возвращает только чётные числа: `[1, 3, 5, 7, 8, 9, 14, 15] -> [8, 14]` | [`EvenIterator`](../src/main/java/by/andd3dfx/iterators/EvenIterator.java) | [video](https://youtu.be/wY5Hg3KrLqw) |
| 12 | Составной итератор из двух обычных: `next()`, `hasNext()`, `remove()` | [`CompositeIterator`](../src/main/java/by/andd3dfx/iterators/CompositeIterator.java) | [video](https://youtu.be/8V_t64QLN7Q) |
| 13 | `CustomIterator<Object>` с неограниченной вложенностью (возвращает `String` или `CustomIterator`) | [`RecursiveIterator`](../src/main/java/by/andd3dfx/iterators/RecursiveIterator.java), related: [`NestedIterator`](../src/main/java/by/andd3dfx/iterators/NestedIterator.java) | [video](https://youtu.be/dnR4xhkdx1I) |
| 14 | Банкомат: выдать заданную сумму купюрами (кол-во купюр ограничено или не ограничено) | [`Atm`](../src/main/java/by/andd3dfx/common/atm/Atm.java) | [1](https://youtu.be/LDKZtDevRRI), [2](https://youtu.be/0-BL-NO9-B8), [3](https://youtu.be/1JrcFU_Wig8) |
| 15 | Колл-центр: минимальное кол-во операторов для набора звонков (похожая задача — можно ли посмотреть все фильмы) | [`MaxPeopleAlive`](../src/main/java/by/andd3dfx/numeric/MaxPeopleAlive.java) (max overlap), [`MovieNight`](../src/main/java/by/andd3dfx/common/MovieNight.java) (no overlap) | [video](https://youtu.be/V1qTYQKxRAA), [video](https://youtu.be/2hGoj3v5JVQ) |
| 16 | Сократитель ссылок | [`UrlShortener`](../src/main/java/by/andd3dfx/common/UrlShortener.java) | [video](https://youtu.be/iUBWIZE_vo4) |
| 17 | Свой кэш: LRU / LFU | [`LRUCache`](../src/main/java/by/andd3dfx/cache/LRUCache.java), [`LFUCacheUsingLinkedHashSet`](../src/main/java/by/andd3dfx/cache/LFUCacheUsingLinkedHashSet.java), [`LFUCacheUsingTime`](../src/main/java/by/andd3dfx/cache/LFUCacheUsingTime.java) | [LRU](https://youtu.be/ZrF5s4_jNZk), [LFU](https://youtu.be/4hhu0cSVUCA), [LFU](https://youtu.be/sZrNyIrwjnc) |
| 18 | Кастомная аннотация: что нужно и как использовать | [`CustomClassAnnotation`](../src/main/java/by/andd3dfx/annotation/CustomClassAnnotation.java), [`CustomMethodAnnotation`](../src/main/java/by/andd3dfx/annotation/CustomMethodAnnotation.java) | [video](https://youtu.be/ERKYwftYjtk) |
| 19 | Insurance number: `XXX-YY-ZZZZ` → `XXX/ZZZZ/YY` | [`InsuranceNumber`](../src/main/java/by/andd3dfx/common/InsuranceNumber.java) | [video](https://youtu.be/SdNLzjbXyo8) |
| 20 | Valid anagram | [`ValidAnagram`](../src/main/java/by/andd3dfx/common/ValidAnagram.java) | [video](https://youtu.be/8doD_ZqlHL0) |
| 21 | Подсчитать корабли на квадратном поле из 0 и 1 | [`CountSeaShips`](../src/main/java/by/andd3dfx/search/CountSeaShips.java) | [video](https://youtu.be/9ypQAA7ilYo) |
| 22 | Найти два числа в массиве, сумма которых равна K | [`FindSumOfTwoInArray`](../src/main/java/by/andd3dfx/search/FindSumOfTwoInArray.java) | [video](https://youtu.be/CrQdpjsr26w) |
| 23 | Прачечная с N стиральными машинами и M людьми в очереди | [`WashMachines`](../src/main/java/by/andd3dfx/search/WashMachines.java) | [video](https://youtu.be/reTyOF3yo5k) |
| 24 | Smallest missing positive integer за O(n) и O(1) памяти | [`FirstSmallestMissingPositive`](../src/main/java/by/andd3dfx/search/FirstSmallestMissingPositive.java) | [video](https://youtu.be/0i7x_YEXOpA) |
| 25 | Binary search в отсортированном массиве | [`BinarySearch`](../src/main/java/by/andd3dfx/search/BinarySearch.java) | [video](https://youtu.be/RaxWD5yAQ9Q) |
| 26 | Сжать строку: `"aaabbcbbb" -> "a3b2cb3"` | [`MakeStringCompact`](../src/main/java/by/andd3dfx/string/MakeStringCompact.java) | [video](https://youtu.be/s3sGF7C6cV8) |
| 27 | Mirror binary tree | [`MirrorTree`](../src/main/java/by/andd3dfx/tree/MirrorTree.java) | [video](https://youtu.be/H2BBCUcVXDM) |
| 28 | Determine height/depth of binary tree | [`TreeHeight`](../src/main/java/by/andd3dfx/tree/TreeHeight.java) | [video](https://youtu.be/xTftgqH0WVI) |
| 29 | Структура данных для папок и файлов + подсчёт размера папки | [`FileSystemTree`](../src/main/java/by/andd3dfx/tree/FileSystemTree.java) | — |

## SQL

SQL tasks are kept in a dedicated folder — see [sql/README.md](../sql/README.md) (tasks `00`–`17`),
with a [video](https://youtu.be/GjDF_LdwYHU) of the solutions.
