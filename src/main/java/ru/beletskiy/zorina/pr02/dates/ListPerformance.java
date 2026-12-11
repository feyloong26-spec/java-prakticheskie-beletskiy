package ru.beletskiy.zorina.pr02.dates;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;
import java.util.stream.IntStream;

public final class ListPerformance {
    private static final List<Integer> SAMPLE = IntStream.range(0, 10_000).boxed().toList();
    private static final int REPETITIONS = 1_000;

    enum Operation {
        INSERT("Вставка в середину"),
        REMOVE("Удаление из середины"),
        APPEND("Добавление в конец"),
        FIND("Поиск по значению");

        final String label;

        Operation(String label) {
            this.label = label;
        }
    }

    record Measurement(long nanos, long checksum, int finalSize) {}

    static Measurement measure(Supplier<List<Integer>> factory, Operation operation, int repetitions) {
        List<Integer> items = factory.get();
        int middle = items.size() / 2;
        long checksum = 0;
        long start = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            switch (operation) {
                case INSERT -> items.add(middle, -i - 1);
                case REMOVE -> checksum += items.remove(middle);
                case APPEND -> items.add(-i - 1);
                case FIND -> checksum += items.indexOf(middle + i % 100);
            }
        }
        return new Measurement(System.nanoTime() - start, checksum, items.size());
    }

    public static void main(String[] args) {
        Supplier<List<Integer>> array = () -> new ArrayList<>(SAMPLE);
        Supplier<List<Integer>> linked = () -> new LinkedList<>(SAMPLE);
        System.out.printf(Locale.ROOT, "%-26s %13s %13s%n", "Операция", "ArrayList", "LinkedList");
        for (Operation operation : Operation.values()) {
            measure(array, operation, REPETITIONS);
            measure(linked, operation, REPETITIONS);
            Measurement first = measure(array, operation, REPETITIONS);
            Measurement second = measure(linked, operation, REPETITIONS);
            if (first.checksum() != second.checksum() || first.finalSize() != second.finalSize()) {
                throw new IllegalStateException("Результаты операций различаются.");
            }
            System.out.printf(Locale.ROOT, "%-26s %10.0f нс %10.0f нс%n", operation.label,
                    (double) first.nanos() / REPETITIONS, (double) second.nanos() / REPETITIONS);
        }
        System.out.println("Приведено среднее время одной операции в этом запуске.");
    }
}
