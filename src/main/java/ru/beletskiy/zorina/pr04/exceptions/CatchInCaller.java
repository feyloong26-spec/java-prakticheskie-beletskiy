package ru.beletskiy.zorina.pr04.exceptions;

public final class CatchInCaller {
    static void printMessage(String key) {
        try {
            System.out.println(ThrowNullKey.getDetails(key));
        } catch (NullPointerException exception) {
            System.out.println("Ошибка при выводе сообщения: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        printMessage("student");
        printMessage(null);
    }
}
