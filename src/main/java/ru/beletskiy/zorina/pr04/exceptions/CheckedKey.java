package ru.beletskiy.zorina.pr04.exceptions;

import java.util.Scanner;

public final class CheckedKey {
    static final class EmptyKeyException extends Exception {
        private static final long serialVersionUID = 1L;

        EmptyKeyException() {
            super("Ключ пуст.");
        }
    }

    static String getDetails(String key) throws EmptyKeyException {
        if (key.isBlank()) {
            throw new EmptyKeyException();
        }
        return "data for " + key;
    }

    static void printDetails(String key) throws EmptyKeyException {
        System.out.println(getDetails(key));
    }

    private static void getKey(Scanner scanner) throws EmptyKeyException {
        System.out.print("Введите ключ: ");
        if (scanner.hasNextLine()) {
            printDetails(scanner.nextLine());
        }
    }

    public static void main(String[] args) {
        try {
            getKey(new Scanner(System.in));
        } catch (EmptyKeyException exception) {
            System.out.println("Исключение дошло до main: " + exception.getMessage());
        }
    }
}
