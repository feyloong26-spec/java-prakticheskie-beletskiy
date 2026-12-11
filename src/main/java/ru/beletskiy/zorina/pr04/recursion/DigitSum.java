package ru.beletskiy.zorina.pr04.recursion;

import java.util.Scanner;

public final class DigitSum {
    static int sum(long number) {
        if (number < 0) {
            throw new IllegalArgumentException("Введите неотрицательное число.");
        }
        return number < 10 ? (int) number : (int) (number % 10) + sum(number / 10);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLong()) {
            try {
                System.out.println(sum(scanner.nextLong()));
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
}
