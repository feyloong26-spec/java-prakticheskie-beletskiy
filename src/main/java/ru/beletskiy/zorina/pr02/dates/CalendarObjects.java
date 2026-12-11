package ru.beletskiy.zorina.pr02.dates;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Scanner;

public final class CalendarObjects {
    static Calendar calendar(int year, int month, int day, int hour, int minute) {
        Calendar result = new GregorianCalendar();
        result.clear();
        result.setLenient(false);
        result.set(year, month - 1, day, hour, minute, 0);
        result.getTimeInMillis();
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] fields = new int[5];
        System.out.println("Введите год, месяц, число, часы и минуты через пробел или с новой строки.");
        for (int i = 0; i < fields.length; i++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Ожидалось пять целых чисел.");
                return;
            }
            fields[i] = scanner.nextInt();
        }
        try {
            Calendar calendar = calendar(fields[0], fields[1], fields[2], fields[3], fields[4]);
            Date date = calendar.getTime();
            SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.ROOT);
            format.setTimeZone(calendar.getTimeZone());
            System.out.println("Date: " + format.format(date));
            System.out.println("Calendar: " + format.format(calendar.getTime()));
            System.out.println("Метки времени совпадают: " + (date.getTime() == calendar.getTimeInMillis()));
        } catch (IllegalArgumentException exception) {
            System.out.println("Некорректная дата или время.");
        }
    }
}
