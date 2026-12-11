package ru.beletskiy.zorina.pr02.dates;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;
import java.util.Objects;

public final class Student {
    private final String name;
    private final LocalDate birthDate;

    public Student(String name, LocalDate birthDate) {
        this.name = Objects.requireNonNull(name);
        this.birthDate = Objects.requireNonNull(birthDate);
    }

    public String formatBirthDate(FormatStyle style) {
        return DateTimeFormatter.ofLocalizedDate(style)
                .withLocale(Locale.forLanguageTag("ru-RU"))
                .format(birthDate);
    }

    public String toString(FormatStyle style) {
        return name + ", дата рождения: " + formatBirthDate(style);
    }

    @Override public String toString() {
        return toString(FormatStyle.MEDIUM);
    }

    public static void main(String[] args) {
        Student student = new Student("Иван Петров", LocalDate.of(2005, 9, 1));
        System.out.println("Короткий формат: " + student.toString(FormatStyle.SHORT));
        System.out.println("Средний формат: " + student);
        System.out.println("Полный формат: " + student.toString(FormatStyle.FULL));
    }
}
