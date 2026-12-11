package ru.beletskiy.zorina.pr04.exceptions;

import java.util.Scanner;

public final class InputDivision {
    static int divide(String text) {
        return 2 / Integer.parseInt(text);
    }

    static String read(Scanner scanner) {
        System.out.print("Введите целое число: ");
        return scanner.hasNext() ? scanner.next() : null;
    }

    static void specificHandlers(String value) {
        try {
            System.out.println(divide(value));
        } catch (NumberFormatException exception) {
            System.out.println("NumberFormatException: введите целое число.");
        } catch (ArithmeticException exception) {
            System.out.println("ArithmeticException: деление на ноль.");
        }
    }

    public static void main(String[] args) {
        String value = read(new Scanner(System.in));
        if (value != null) {
            specificHandlers(value);
        }
    }
}
