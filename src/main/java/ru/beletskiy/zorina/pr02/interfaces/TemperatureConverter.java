package ru.beletskiy.zorina.pr02.interfaces;

import java.util.Locale;
import java.util.Scanner;

public final class TemperatureConverter {
    static final Convertable TO_KELVIN = celsius -> celsius + 273.15;
    static final Convertable TO_FAHRENHEIT = celsius -> celsius * 9.0 / 5.0 + 32.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите температуру в градусах Цельсия: ");
        if (!scanner.hasNext()) {
            return;
        }
        try {
            double celsius = Double.parseDouble(scanner.next().replace(',', '.'));
            if (!Double.isFinite(celsius)) {
                throw new NumberFormatException();
            }
            System.out.printf(Locale.ROOT, "%.2f K, %.2f °F%n",
                    TO_KELVIN.convert(celsius), TO_FAHRENHEIT.convert(celsius));
        } catch (NumberFormatException exception) {
            System.out.println("Ожидалось конечное число.");
        }
    }
}
