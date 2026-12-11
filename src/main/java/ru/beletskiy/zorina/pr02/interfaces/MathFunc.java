package ru.beletskiy.zorina.pr02.interfaces;

import java.util.Locale;

public final class MathFunc implements MathCalculable {
    @Override public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    @Override public double modulus(double real, double imaginary) {
        return Math.hypot(real, imaginary);
    }

    public double circumference(double radius) {
        if (radius < 0 || !Double.isFinite(radius)) {
            throw new IllegalArgumentException("Радиус должен быть конечным и неотрицательным.");
        }
        return 2 * MathCalculable.PI * radius;
    }

    public static void main(String[] args) {
        MathFunc functions = new MathFunc();
        MathCalculable calculator = functions;
        System.out.printf(Locale.ROOT, "2^5 = %.0f%n", calculator.power(2, 5));
        System.out.printf(Locale.ROOT, "|3 + 4i| = %.0f%n", calculator.modulus(3, 4));
        System.out.printf(Locale.ROOT, "Длина окружности радиуса 3: %.4f%n", functions.circumference(3));
    }
}
