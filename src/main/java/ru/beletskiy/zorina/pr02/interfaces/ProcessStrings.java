package ru.beletskiy.zorina.pr02.interfaces;

public final class ProcessStrings implements StringOperations {
    @Override public int count(String text) {
        return text.codePointCount(0, text.length());
    }

    @Override public String oddPositions(String text) {
        StringBuilder result = new StringBuilder();
        for (int offset = 0, position = 1; offset < text.length(); position++) {
            int symbol = text.codePointAt(offset);
            if (position % 2 != 0) {
                result.appendCodePoint(symbol);
            }
            offset += Character.charCount(symbol);
        }
        return result.toString();
    }

    @Override public String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    public static void main(String[] args) {
        StringOperations operations = new ProcessStrings();
        String text = args.length > 0 ? args[0] : "Интерфейс";
        System.out.println("Строка: " + text);
        System.out.println("Количество символов: " + operations.count(text));
        System.out.println("Нечётные позиции: " + operations.oddPositions(text));
        System.out.println("Инверсия: " + operations.reverse(text));
    }
}
