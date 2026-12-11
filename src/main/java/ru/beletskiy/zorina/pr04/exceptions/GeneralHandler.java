package ru.beletskiy.zorina.pr04.exceptions;

import java.util.Scanner;

public final class GeneralHandler {
    public static void main(String[] args) {
        String value = InputDivision.read(new Scanner(System.in));
        if (value == null) {
            return;
        }

        try {
            System.out.println(InputDivision.divide(value));
        } catch (Exception exception) {
            // Узкие обработчики после Exception были бы недостижимы.
            System.out.println("Общий обработчик: " + exception.getClass().getSimpleName());
        }
    }
}
