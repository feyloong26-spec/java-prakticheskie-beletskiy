package ru.beletskiy.zorina.pr02.dates;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.Scanner;

public final class AssignmentDates {
    public static void main(String[] args) {
        System.out.println("Разработчик: Белецкий");
        String input;
        if (args.length == 0) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Дата и время получения задания (ДД.ММ.ГГГГ ЧЧ:ММ): ");
            if (!scanner.hasNextLine()) {
                return;
            }
            input = scanner.nextLine();
        } else {
            input = String.join(" ", args);
        }

        try {
            LocalDateTime received = DateInput.parse(input);
            Date submitted = new Date();
            LocalDateTime submittedAt = LocalDateTime.ofInstant(submitted.toInstant(), ZoneId.systemDefault());
            System.out.println("Получено: " + DateInput.MINUTE.format(received));
            System.out.println("Сдано: " + DateInput.SECOND.format(submittedAt));
        } catch (DateTimeParseException exception) {
            System.out.println("Введите корректную дату и время в формате ДД.ММ.ГГГГ ЧЧ:ММ.");
        }
    }
}
