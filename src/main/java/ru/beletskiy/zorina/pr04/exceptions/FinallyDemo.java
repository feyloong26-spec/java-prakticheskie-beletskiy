package ru.beletskiy.zorina.pr04.exceptions;

import java.util.Scanner;

public final class FinallyDemo {
    public static void main(String[] args) {
        String value = InputDivision.read(new Scanner(System.in));
        if (value == null) {
            return;
        }

        try {
            InputDivision.specificHandlers(value);
        } finally {
            System.out.println("Блок finally выполнен.");
        }
    }
}
