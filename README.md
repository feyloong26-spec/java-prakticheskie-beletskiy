# Практические работы по ООАиП на Java

Белецкий А. Ю. · УИБО-03-24 · РТУ МИРЭА

В Maven-проекте с целевой версией Java 17 у каждого задания своя точка входа и конфигурация IntelliJ IDEA. Ниже перечислены 28 заданий первого комплекта и 39 Java-запусков по ПР 3–6 Зориной.

## Выполненные задания

| Задание и исходный код | Что реализовано |
| --- | --- |
| [`01.03`](src/main/java/ru/beletskiy/tasks/ch01/z03/Main.java) — Часть 1 / Задание 3 — массив for | Расчёт суммы и среднего арифметического массива циклом `for`. |
| [`01.04`](src/main/java/ru/beletskiy/tasks/ch01/z04/Main.java) — Часть 1 / Задание 4 — ввод и циклы | Ввод массива через `do while`, расчёт суммы, минимума и максимума через `while`. |
| [`01.05`](src/main/java/ru/beletskiy/tasks/ch01/z05/Main.java) — Часть 1 / Задание 5 — аргументы | Вывод аргументов командной строки с их индексами. |
| [`01.06`](src/main/java/ru/beletskiy/tasks/ch01/z06/Main.java) — Часть 1 / Задание 6 — гарм. ряд | Вычисление первых десяти членов гармонического ряда и накопленной суммы. |
| [`01.07`](src/main/java/ru/beletskiy/tasks/ch01/z07/Main.java) — Часть 1 / Задание 7 — факториал | Вычисление факториала отдельным методом для целых чисел от 0 до 20. |
| [`02.01`](src/main/java/ru/beletskiy/tasks/ch02/z01/Main.java) — Часть 2 / Автор (Author) | Класс `Author` с именем, полом и изменяемым адресом электронной почты. |
| [`02.02`](src/main/java/ru/beletskiy/tasks/ch02/z02/Main.java) — Часть 2 / Мяч (Ball) | Класс `Ball` с координатами и методами перемещения. |
| [`03.01`](src/main/java/ru/beletskiy/tasks/ch03/z01/Main.java) — Часть 3 / Задание 1 — Shape | Абстрактный `Shape` и наследники `Circle`, `Rectangle`, `Square`. Площади, периметры и приведение типов. |
| [`03.02`](src/main/java/ru/beletskiy/tasks/ch03/z02/Main.java) — Часть 3 / Задание 2 — Movable | Интерфейс `Movable` и реализации для точки и круга. |
| [`03.ДОП`](src/main/java/ru/beletskiy/tasks/ch03/extra/Main.java) — Часть 3 / Дополнение — MovableRectangle | Движущийся прямоугольник с двумя вершинами и проверкой равенства их скоростей. |
| [`04.01`](src/main/java/ru/beletskiy/tasks/ch04/z01/Main.java) — ПР4 / Задание 1 — Времена года | Перечисление сезонов со средней температурой, описанием и выбором через `switch`. |
| [`04.02`](src/main/java/ru/beletskiy/tasks/ch04/z02/Main.java) — ПР4 / Задание 2 — Ателье | Размеры одежды, модели предметов и подбор мужского и женского ассортимента. |
| [`04.03`](src/main/java/ru/beletskiy/tasks/ch04/z03/Main.java) — ПР4 / Задание 3 — Магазин | Консольный магазин с учебной авторизацией, категориями, каталогом, корзиной и имитацией покупки. |
| [`04.04`](src/main/java/ru/beletskiy/tasks/ch04/z04/Main.java) — ПР4 / Задание 4 — Компьютер | Модель компьютера из процессора, памяти и монитора. Проверка требований к ОЗУ и числу ядер. |
| [`04.1-01`](src/main/java/ru/beletskiy/tasks/ch041/z01/Main.java) — ПР4.1 / Задание 1 — фигуры | Вычисление площади и периметра разных фигур через общий тип `Shape`. |
| [`04.1-02`](src/main/java/ru/beletskiy/tasks/ch041/z02/Main.java) — ПР4.1 / Задание 2 — Phone | Три конструктора `Phone`, перегрузка `receiveCall` и отправка сообщения списку номеров. |
| [`04.1-03`](src/main/java/ru/beletskiy/tasks/ch041/z03/Main.java) — ПР4.1 / Задание 3 — Person | Два конструктора `Person`, методы `talk` и `move`. |
| [`04.1-04`](src/main/java/ru/beletskiy/tasks/ch041/z04/Main.java) — ПР4.1 / Задание 4 — Matrix | Сложение матриц, умножение на число и на другую матрицу. |
| [`04.1-05`](src/main/java/ru/beletskiy/tasks/ch041/z05/Main.java) — ПР4.1 / Задание 5 — библиотека | Модели читателя и книги. Перегрузки выдачи и возврата по количеству, названиям и объектам книг. |
| [`04.1-06`](src/main/java/ru/beletskiy/tasks/ch041/z06/Main.java) — ПР4.1 / Задание 6 — Employer | Расчёт годового дохода сотрудника и менеджера через переопределённый метод. |
| [`04.1-07`](src/main/java/ru/beletskiy/tasks/ch041/z07/Main.java) — ПР4.1 / Задание 7 — учащиеся | Массив учащихся и разделение объектов на школьников и студентов. |
| [`04.1-08`](src/main/java/ru/beletskiy/tasks/ch041/z08/Main.java) — ПР4.1 / Задание 8 — abstract Shape | Демонстрация абстрактного `Shape` и реализации методов в наследниках. |
| [`04.1-09`](src/main/java/ru/beletskiy/tasks/ch041/z09/Main.java) — ПР4.1 / Задание 9 — мебель | Модели мебели, список товаров и расчёт их общей стоимости. |
| [`04.1-10`](src/main/java/ru/beletskiy/tasks/ch041/z10/Main.java) — ПР4.1 / Задание 10 — транспорт | Расчёт времени поездки и стоимости перевозки пассажиров и груза. Скорости и тарифы заданы для примера. |
| [`05.01`](src/main/java/ru/beletskiy/tasks/extra/err1/Main.java) — Доп. / Упр. 1 — ошибка конструктора | Разбор вызова отсутствующего конструктора и пример создания объекта с аргументом. |
| [`05.02`](src/main/java/ru/beletskiy/tasks/extra/err2/Main.java) — Доп. / Упр. 2 — boolean | Демонстрация значения `false` по умолчанию для поля `boolean`. |
| [`05.03`](src/main/java/ru/beletskiy/tasks/extra/rect/Main.java) — Доп. / Задание 1 — Rectangle | Модель прямоугольника с двумя конструкторами и расчётом площади и периметра. |
| [`05.04`](src/main/java/ru/beletskiy/tasks/extra/stock/Main.java) — Доп. / Задание 2 — Stock | Расчёт процентного изменения цены акции. |
| [`99.00`](src/main/java/ru/beletskiy/tasks/tests/verify/Main.java) — ПРОВЕРКА — автоматические тесты | 25 проверок вычислений и поведения классов. |

## Материалы проекта

- [Конфигурации IntelliJ IDEA](.run/) для всех 28 заданий и общей проверки `99.00`.
- UML-диаграммы [Author](docs/Author.svg), [Ball](docs/Ball.svg), [Shape](docs/Shape.svg), [Movable](docs/Movable.svg) и [дополнительных заданий](docs/Additional.svg).

## Практики Зориной № 3–6

В IntelliJ IDEA конфигурации этих работ начинаются с `З03`, `З04`, `З05` или `З06`.

### ПР 3, часть 1 · Swing

| Задание | Что реализовано |
| --- | --- |
| [`З03.1.01`](src/main/java/ru/beletskiy/zorina/pr03/swing/MatchScoreboard.java) | Табло AC Milan — Real Madrid |
| [`З03.1.02`](src/main/java/ru/beletskiy/zorina/pr03/swing/RandomShapes.java) | 20 случайных фигур |
| [`З03.1.03`](src/main/java/ru/beletskiy/zorina/pr03/swing/ImageViewer.java) | Открытие изображения по пути из аргументов |
| [`З03.1.04`](src/main/java/ru/beletskiy/zorina/pr03/swing/FrameAnimation.java) | Покадровая анимация |

### ПР 3, часть 2 · static и массивы объектов

| Задание | Что реализовано |
| --- | --- |
| [`З03.2.01`](src/main/java/ru/beletskiy/zorina/pr03/objects/MemberAccess.java) | Доступ к полям и методам класса и экземпляра |
| [`З03.2.02`](src/main/java/ru/beletskiy/zorina/pr03/objects/StaticKeywords.java) | Модификатор static в классе Test |
| [`З03.2.03`](src/main/java/ru/beletskiy/zorina/pr03/objects/InstanceMethods.java) | Вызовы методов класса и экземпляра |
| [`З03.2.04`](src/main/java/ru/beletskiy/zorina/pr03/objects/DateArray.java) | Инициализация массива объектов Date |
| [`З03.2.05`](src/main/java/ru/beletskiy/zorina/pr03/objects/LargestCircle.java) | Круг с наибольшей площадью |
| [`З03.2.06`](src/main/java/ru/beletskiy/zorina/pr03/objects/StopWatch.java) | Класс секундомера |
| [`З03.2.ДЗ`](src/main/java/ru/beletskiy/zorina/pr03/objects/SelectionSortTiming.java) | Домашнее задание · замер сортировки 100 000 чисел |

### ПР 3, часть 3 · вложенные классы и события

| Задание | Что реализовано |
| --- | --- |
| [`З03.3.01`](src/main/java/ru/beletskiy/zorina/pr03/swing/TwoNumberCalculator.java) | Калькулятор двух чисел |
| [`З03.3.02`](src/main/java/ru/beletskiy/zorina/pr03/swing/CountryMenu.java) | Выбор страны в JComboBox |
| [`З03.3.03`](src/main/java/ru/beletskiy/zorina/pr03/swing/TextEditor.java) | Редактор с меню «Файл», «Правка» и «Справка» |
| [`З03.3.04`](src/main/java/ru/beletskiy/zorina/pr03/swing/KeypadCalculator.java) | Калькулятор с сеткой кнопок |

### ПР 4, часть 1 · рекурсия, вариант 3

| Задание | Что реализовано |
| --- | --- |
| [`З04.1.03`](src/main/java/ru/beletskiy/zorina/pr04/recursion/RangeSequence.java) | Числа от A до B |
| [`З04.1.04`](src/main/java/ru/beletskiy/zorina/pr04/recursion/DigitSumCount.java) | Подсчёт чисел с заданной суммой цифр |
| [`З04.1.05`](src/main/java/ru/beletskiy/zorina/pr04/recursion/DigitSum.java) | Сумма цифр числа |
| [`З04.1.06`](src/main/java/ru/beletskiy/zorina/pr04/recursion/Primality.java) | Проверка числа на простоту |
| [`З04.1.07`](src/main/java/ru/beletskiy/zorina/pr04/recursion/PrimeFactorization.java) | Разложение на простые множители |

### ПР 4, часть 2 · исключения

| Задание | Что реализовано |
| --- | --- |
| [`З04.2.01`](src/main/java/ru/beletskiy/zorina/pr04/exceptions/DivisionByZero.java) | Деление на ноль и перехват ArithmeticException |
| [`З04.2.02`](src/main/java/ru/beletskiy/zorina/pr04/exceptions/InputDivision.java) | Раздельные обработчики исключений |
| [`З04.2.03`](src/main/java/ru/beletskiy/zorina/pr04/exceptions/GeneralHandler.java) | Общий обработчик Exception |
| [`З04.2.04`](src/main/java/ru/beletskiy/zorina/pr04/exceptions/FinallyDemo.java) | Блок finally |
| [`З04.2.05`](src/main/java/ru/beletskiy/zorina/pr04/exceptions/ThrowNullKey.java) | Генерация исключения для null |
| [`З04.2.06`](src/main/java/ru/beletskiy/zorina/pr04/exceptions/CatchInCaller.java) | Перехват исключения в вызывающем методе |
| [`З04.2.07`](src/main/java/ru/beletskiy/zorina/pr04/exceptions/CheckedKey.java) | Передача проверяемого исключения через throws |
| [`З04.2.08`](src/main/java/ru/beletskiy/zorina/pr04/exceptions/RetryKey.java) | Повторный ввод после исключения |

### ПР 5 · сортировка студентов

| Задание | Что реализовано |
| --- | --- |
| [`З05.01`](src/main/java/ru/beletskiy/zorina/pr05/InsertionSortStudents.java) | Сортировка вставками по iDNumber |
| [`З05.02`](src/main/java/ru/beletskiy/zorina/pr05/SortingStudentsByGPA.java) | Быстрая сортировка по убыванию GPA |
| [`З05.03`](src/main/java/ru/beletskiy/zorina/pr05/MergeStudentLists.java) | Объединение двух списков сортировкой слиянием |
| [`З05.04`](src/main/java/ru/beletskiy/zorina/pr05/ComparableDemo.java) | Реализация Comparable для Student |

### ПР 6, часть 1 · коллекции

| Задание | Что реализовано |
| --- | --- |
| [`З06.1.01`](src/main/java/ru/beletskiy/zorina/pr06/ArrayListDemo.java) | Операции ArrayList |
| [`З06.1.02`](src/main/java/ru/beletskiy/zorina/pr06/LinkedListDemo.java) | Операции LinkedList и очереди |
| [`З06.1.03`](src/main/java/ru/beletskiy/zorina/pr06/DynamicArrayDemo.java) | Собственная коллекция на расширяемом массиве |

### ПР 6, часть 2 · файлы

| Задание | Что реализовано |
| --- | --- |
| [`З06.2.01`](src/main/java/ru/beletskiy/zorina/pr06/WriteText.java) | Запись введённого текста в новый файл |
| [`З06.2.02`](src/main/java/ru/beletskiy/zorina/pr06/ReadText.java) | Вывод содержимого файла |
| [`З06.2.03`](src/main/java/ru/beletskiy/zorina/pr06/ReplaceText.java) | Замена содержимого файла |
| [`З06.2.04`](src/main/java/ru/beletskiy/zorina/pr06/AppendText.java) | Добавление текста в конец файла |

### Материалы практик Зориной

- [UML класса StopWatch](docs/zorina/StopWatch.md) и [изображение для запуска З03.1.03](docs/zorina/example.png).
- [Мастерская по рекурсии на Python](src/main/python/zorina/pr04/recursion_workshop.py) содержит четыре решения из HTML-материала. Команды `sum`, `power`, `reverse` и `fib` запускают их по отдельности.
- Задания по файлам используют текст UTF-8. Все четыре конфигурации работают с `practice6.txt` в корне проекта или с путём, переданным первым аргументом.
