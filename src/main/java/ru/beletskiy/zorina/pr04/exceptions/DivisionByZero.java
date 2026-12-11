package ru.beletskiy.zorina.pr04.exceptions;

public final class DivisionByZero {
    private static int integerDivision(int divisor) {
        return 2 / divisor;
    }

    private static void handledDivision(int divisor) {
        try {
            System.out.println(integerDivision(divisor));
        } catch (ArithmeticException exception) {
            System.out.println("Деление на ноль перехвачено в методе.");
        }
    }

    public static void main(String[] args) {
        try {
            integerDivision(0);
        } catch (ArithmeticException exception) {
            // Перехват на уровне вызова сохраняет вывод всех трёх этапов эксперимента.
            System.out.println("2 / 0 выбрасывает " + exception.getClass().getSimpleName());
        }

        System.out.println("2.0 / 0.0 = " + (2.0 / 0.0));
        handledDivision(0);
        System.out.println("Выполнение продолжилось.");
    }
}
