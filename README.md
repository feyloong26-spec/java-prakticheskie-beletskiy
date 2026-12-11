# Практические работы по ООАиП на Java

Белецкий А. Ю. · УИБО-03-24 · РТУ МИРЭА

Проект Java 17 с отдельными конфигурациями запуска в IntelliJ IDEA.

[ПР №1](#практическая-работа-1) · [ПР №2](#практическая-работа-2) · [ПР №3](#практическая-работа-3) · [ПР №4](#практическая-работа-4) · [ПР №5](#практическая-работа-5) · [ПР №6](#практическая-работа-6)

## Практическая работа 1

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

## Практическая работа 2

Интерфейсы, строки, дата и время. Конфигурации IntelliJ IDEA начинаются с `З02`.

### Часть 1. Интерфейсы

| Задание и исходный код | Что реализовано |
| --- | --- |
| 1–2 | Готовые классы первого комплекта: [MovablePoint](src/main/java/ru/beletskiy/part3/movable/MovablePoint.java), [MovableCircle](src/main/java/ru/beletskiy/part3/movable/MovableCircle.java) и [MovableRectangle](src/main/java/ru/beletskiy/part3/movable/MovableRectangle.java). |
| [`З02.1.03`](src/main/java/ru/beletskiy/zorina/pr02/interfaces/NameableDemo.java) | Имена объектов через Nameable. |
| [`З02.1.04`](src/main/java/ru/beletskiy/zorina/pr02/interfaces/PriceableDemo.java) | Цены объектов через Priceable. |
| 5 | [UML-диаграмма Movable в draw.io](docs/zorina/pr02/Movable_UML.drawio) и ранее разработанные классы точки и круга. |
| [`З02.1.06–09`](src/main/java/ru/beletskiy/zorina/pr02/printing/PrintingDemo.java) | Printable, книга, журнал и магазин. |
| [`З02.1.10`](src/main/java/ru/beletskiy/zorina/pr02/shop/ComputerStore.java) | Магазин компьютеров с вводом, поиском и удалением. |
| [`З02.1.11`](src/main/java/ru/beletskiy/zorina/pr02/interfaces/TemperatureConverter.java) | Перевод температуры из градусов Цельсия. |
| [`З02.1.12`](src/main/java/ru/beletskiy/zorina/pr02/text/UndoStringBuilder.java) | Текстовый буфер с отменой операций. |
| [`З02.1.13`](src/main/java/ru/beletskiy/zorina/pr02/text/ObservableStringBuilder.java) | Оповещение наблюдателей при изменении текста. |

### Часть 2. Реализация интерфейсов

| Задание и исходный код | Что реализовано |
| --- | --- |
| [`З02.2.01–03`](src/main/java/ru/beletskiy/zorina/pr02/interfaces/MovementDemo.java) | Движение прямоугольника и SpeedTest. |
| [`З02.2.04`](src/main/java/ru/beletskiy/zorina/pr02/interfaces/MathFunc.java) | Степень, модуль комплексного числа и длина окружности. |
| [`З02.2.05–06`](src/main/java/ru/beletskiy/zorina/pr02/interfaces/ProcessStrings.java) | Подсчёт символов, нечётные позиции и инверсия. |
| [`З02.2.07–08`](src/main/java/ru/beletskiy/zorina/pr02/printing/PublicationFilter.java) | Фильтрация книг и журналов. |

### Часть 3. Дата и время

| Задание и исходный код | Что реализовано |
| --- | --- |
| [`З02.3.01`](src/main/java/ru/beletskiy/zorina/pr02/dates/AssignmentDates.java) | Дата получения и системное время сдачи. |
| [`З02.3.02`](src/main/java/ru/beletskiy/zorina/pr02/dates/DateComparison.java) | Сравнение введённой даты с системным временем. |
| [`З02.3.03`](src/main/java/ru/beletskiy/zorina/pr02/dates/Student.java) | Форматирование даты рождения студента. |
| [`З02.3.04`](src/main/java/ru/beletskiy/zorina/pr02/dates/CalendarObjects.java) | Создание объектов Date и Calendar. |
| [`З02.3.05`](src/main/java/ru/beletskiy/zorina/pr02/dates/ListPerformance.java) | Сравнение операций ArrayList и LinkedList. |

## Практическая работа 3

### Часть 1. Swing

| Задание | Что реализовано |
| --- | --- |
| [`З03.1.01`](src/main/java/ru/beletskiy/zorina/pr03/swing/MatchScoreboard.java) | Табло AC Milan — Real Madrid |
| [`З03.1.02`](src/main/java/ru/beletskiy/zorina/pr03/swing/RandomShapes.java) | 20 случайных фигур |
| [`З03.1.03`](src/main/java/ru/beletskiy/zorina/pr03/swing/ImageViewer.java) | Открытие изображения по пути из аргументов |
| [`З03.1.04`](src/main/java/ru/beletskiy/zorina/pr03/swing/FrameAnimation.java) | Покадровая анимация |

### Часть 2. Static и массивы объектов

| Задание | Что реализовано |
| --- | --- |
| [`З03.2.01`](src/main/java/ru/beletskiy/zorina/pr03/objects/MemberAccess.java) | Доступ к полям и методам класса и экземпляра |
| [`З03.2.02`](src/main/java/ru/beletskiy/zorina/pr03/objects/StaticKeywords.java) | Модификатор static в классе Test |
| [`З03.2.03`](src/main/java/ru/beletskiy/zorina/pr03/objects/InstanceMethods.java) | Вызовы методов класса и экземпляра |
| [`З03.2.04`](src/main/java/ru/beletskiy/zorina/pr03/objects/DateArray.java) | Инициализация массива объектов Date |
| [`З03.2.05`](src/main/java/ru/beletskiy/zorina/pr03/objects/LargestCircle.java) | Круг с наибольшей площадью |
| [`З03.2.06`](src/main/java/ru/beletskiy/zorina/pr03/objects/StopWatch.java) | Класс секундомера |
| [`З03.2.ДЗ`](src/main/java/ru/beletskiy/zorina/pr03/objects/SelectionSortTiming.java) | Домашнее задание · замер сортировки 100 000 чисел |

### Часть 3. Вложенные классы и события

| Задание | Что реализовано |
| --- | --- |
| [`З03.3.01`](src/main/java/ru/beletskiy/zorina/pr03/swing/TwoNumberCalculator.java) | Калькулятор двух чисел |
| [`З03.3.02`](src/main/java/ru/beletskiy/zorina/pr03/swing/CountryMenu.java) | Выбор страны в JComboBox |
| [`З03.3.03`](src/main/java/ru/beletskiy/zorina/pr03/swing/TextEditor.java) | Редактор с меню «Файл», «Правка» и «Справка» |
| [`З03.3.04`](src/main/java/ru/beletskiy/zorina/pr03/swing/KeypadCalculator.java) | Калькулятор с сеткой кнопок |

[UML класса StopWatch](docs/zorina/StopWatch.md) и [изображение для запуска З03.1.03](docs/zorina/example.png).

## Практическая работа 4

### Часть 1. Рекурсия, вариант 3

| Задание | Что реализовано |
| --- | --- |
| [`З04.1.03`](src/main/java/ru/beletskiy/zorina/pr04/recursion/RangeSequence.java) | Числа от A до B |
| [`З04.1.04`](src/main/java/ru/beletskiy/zorina/pr04/recursion/DigitSumCount.java) | Подсчёт чисел с заданной суммой цифр |
| [`З04.1.05`](src/main/java/ru/beletskiy/zorina/pr04/recursion/DigitSum.java) | Сумма цифр числа |
| [`З04.1.06`](src/main/java/ru/beletskiy/zorina/pr04/recursion/Primality.java) | Проверка числа на простоту |
| [`З04.1.07`](src/main/java/ru/beletskiy/zorina/pr04/recursion/PrimeFactorization.java) | Разложение на простые множители |

### Часть 2. Исключения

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

[Мастерская по рекурсии на Python](src/main/python/zorina/pr04/recursion_workshop.py) содержит четыре решения. Команды `sum`, `power`, `reverse` и `fib` запускают их по отдельности.

## Практическая работа 5

Сортировка студентов.

| Задание | Что реализовано |
| --- | --- |
| [`З05.01`](src/main/java/ru/beletskiy/zorina/pr05/InsertionSortStudents.java) | Сортировка вставками по iDNumber |
| [`З05.02`](src/main/java/ru/beletskiy/zorina/pr05/SortingStudentsByGPA.java) | Быстрая сортировка по убыванию GPA |
| [`З05.04`](src/main/java/ru/beletskiy/zorina/pr05/ComparableDemo.java) | Реализация Comparable для Student |

## Практическая работа 6

### Часть 1. Коллекции

| Задание | Что реализовано |
| --- | --- |
| [`З06.1.01`](src/main/java/ru/beletskiy/zorina/pr06/ArrayListDemo.java) | Операции ArrayList |
| [`З06.1.02`](src/main/java/ru/beletskiy/zorina/pr06/LinkedListDemo.java) | Операции LinkedList и очереди |
| [`З06.1.03`](src/main/java/ru/beletskiy/zorina/pr06/DynamicArrayDemo.java) | Собственная коллекция на расширяемом массиве |

### Часть 2. Файлы

| Задание | Что реализовано |
| --- | --- |
| [`З06.2.01`](src/main/java/ru/beletskiy/zorina/pr06/WriteText.java) | Запись введённого текста в новый файл |
| [`З06.2.02`](src/main/java/ru/beletskiy/zorina/pr06/ReadText.java) | Вывод содержимого файла |
| [`З06.2.03`](src/main/java/ru/beletskiy/zorina/pr06/ReplaceText.java) | Замена содержимого файла |
| [`З06.2.04`](src/main/java/ru/beletskiy/zorina/pr06/AppendText.java) | Добавление текста в конец файла |

Задания по файлам используют UTF-8. Все четыре конфигурации работают с `practice6.txt` в корне проекта или с путём, переданным первым аргументом.
