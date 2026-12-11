package ru.beletskiy.zorina.pr03.objects;

import java.util.Random;

public final class SelectionSortTiming {
    static void sort(int[] values) {
        for (int index = 0; index < values.length - 1; index++) {
            int minimum = index;
            for (int next = index + 1; next < values.length; next++) {
                if (values[next] < values[minimum]) {
                    minimum = next;
                }
            }

            int value = values[index];
            values[index] = values[minimum];
            values[minimum] = value;
        }
    }

    public static void main(String[] args) {
        int[] values = new Random(3).ints(100_000).toArray();
        StopWatch watch = new StopWatch();
        sort(values);
        watch.stop();
        System.out.println("Отсортировано чисел: " + values.length);
        System.out.println("Метод выбора: " + watch.getElapsedTime() + " мс");
    }
}
