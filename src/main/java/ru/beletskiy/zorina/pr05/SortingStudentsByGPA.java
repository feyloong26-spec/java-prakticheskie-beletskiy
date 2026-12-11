package ru.beletskiy.zorina.pr05;

import java.util.Arrays;
import java.util.Comparator;

public final class SortingStudentsByGPA implements Comparator<Student> {
    @Override public int compare(Student first, Student second) {
        return Double.compare(second.gpa(), first.gpa());
    }

    void sort(Student[] students) {
        quickSort(students, 0, students.length - 1);
    }

    private void quickSort(Student[] students, int first, int last) {
        while (first < last) {
            Student pivot = students[first + (last - first) / 2];
            int lower = first;
            int current = first;
            int upper = last;
            // Элементы с тем же баллом остаются в средней части и больше не сортируются.
            while (current <= upper) {
                int order = compare(students[current], pivot);
                if (order < 0) {
                    swap(students, current++, lower++);
                } else if (order > 0) {
                    swap(students, current, upper--);
                } else {
                    current++;
                }
            }

            // Рекурсивно обрабатываем меньшую часть, чтобы ограничить глубину стека.
            if (lower - first < last - upper) {
                quickSort(students, first, lower - 1);
                first = upper + 1;
            } else {
                quickSort(students, upper + 1, last);
                last = lower - 1;
            }
        }
    }

    private static void swap(Student[] students, int first, int second) {
        Student saved = students[first];
        students[first] = students[second];
        students[second] = saved;
    }

    public static void main(String[] args) {
        Student[] students = Student.example();
        new SortingStudentsByGPA().sort(students);
        Arrays.stream(students).forEach(System.out::println);
    }
}
