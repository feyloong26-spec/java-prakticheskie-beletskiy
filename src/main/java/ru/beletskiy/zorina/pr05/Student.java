package ru.beletskiy.zorina.pr05;

import java.util.Objects;

public record Student(int idNumber, String name, double gpa) implements Comparable<Student> {
    public Student {
        Objects.requireNonNull(name, "Имя студента обязательно.");
        if (!Double.isFinite(gpa)) {
            throw new IllegalArgumentException("Балл должен быть конечным числом.");
        }
    }

    @Override public int compareTo(Student other) {
        return Integer.compare(idNumber, other.idNumber);
    }

    static Student[] example() {
        return new Student[]{
                new Student(104, "Петров", 4.4),
                new Student(101, "Иванова", 4.9),
                new Student(103, "Смирнов", 3.7),
                new Student(102, "Ким", 4.7)
        };
    }
}
