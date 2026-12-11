package ru.beletskiy.zorina.pr04.exceptions;

import java.util.Scanner;

public final class RetryKey {
    static void getKey(Scanner scanner) {
        for (int attempt = 0; attempt < 2; attempt++) {
            System.out.print("Введите ключ: ");
            if (!scanner.hasNextLine()) {
                return;
            }
            try {
                CheckedKey.printDetails(scanner.nextLine());
                return;
            } catch (CheckedKey.EmptyKeyException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        getKey(new Scanner(System.in));
    }
}
