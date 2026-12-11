package ru.beletskiy.zorina.pr03.swing;

import java.math.BigDecimal;
import java.math.MathContext;

final class Arithmetic {
    private Arithmetic() {}

    static BigDecimal number(String text) {
        return new BigDecimal(text.strip().replace(',', '.'));
    }

    static BigDecimal calculate(BigDecimal first, BigDecimal second, String operation) {
        return switch (operation) {
            case "+" -> first.add(second);
            case "-" -> first.subtract(second);
            case "*" -> first.multiply(second);
            case "/" -> first.divide(second, MathContext.DECIMAL128);
            default -> throw new IllegalArgumentException("Неизвестная операция: " + operation);
        };
    }

    static String display(BigDecimal number) {
        return number.stripTrailingZeros().toPlainString();
    }
}
