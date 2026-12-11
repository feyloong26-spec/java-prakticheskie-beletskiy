package ru.beletskiy.zorina.pr03.objects;

import java.util.Date;

public final class DateArray {
    public static void main(String[] args) {
        Date[] dates = new Date[10];
        System.out.println("До создания объекта: " + dates[0]);
        // Массив создаёт десять ссылок со значением null, сами объекты Date нужно создать отдельно.
        dates[0] = new Date();
        System.out.println("После создания объекта: " + dates[0].toString());
    }
}
