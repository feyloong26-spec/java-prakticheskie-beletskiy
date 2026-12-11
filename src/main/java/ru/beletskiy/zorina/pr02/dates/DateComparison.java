package ru.beletskiy.zorina.pr02.dates;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public final class DateComparison {
    static String compare(LocalDateTime input, LocalDateTime current) {
        int order = input.truncatedTo(ChronoUnit.MINUTES).compareTo(current.truncatedTo(ChronoUnit.MINUTES));
        if (order < 0) {
            return "Введённые дата и время раньше системных.";
        }
        if (order > 0) {
            return "Введённые дата и время позже системных.";
        }
        return "Дата и время совпадают с точностью до минуты.";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Дата и время (ДД.ММ.ГГГГ ЧЧ:ММ): ");
        if (!scanner.hasNextLine()) {
            return;
        }
        try {
            LocalDateTime input = DateInput.parse(scanner.nextLine());
            LocalDateTime current = LocalDateTime.now();
            System.out.println("Системное время: " + DateInput.MINUTE.format(current));
            System.out.println(compare(input, current));
        } catch (DateTimeParseException exception) {
            System.out.println("Некорректная дата или время.");
        }
    }
}
