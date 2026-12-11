# UML класса StopWatch

```mermaid
classDiagram
    class StopWatch {
        -Clock clock
        -long startTime
        -long endTime
        +StopWatch()
        +getStartTime() long
        +getEndTime() long
        +start() void
        +stop() void
        +getElapsedTime() long
    }
```

Конструктор запускает секундомер. Время начала, конца и длительность измеряются в миллисекундах. Клиент `SelectionSortTiming` замеряет сортировку выбором 100 000 чисел.
