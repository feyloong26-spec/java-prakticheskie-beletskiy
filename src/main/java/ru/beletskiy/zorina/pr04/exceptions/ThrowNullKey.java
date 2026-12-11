package ru.beletskiy.zorina.pr04.exceptions;

public final class ThrowNullKey {
    private static void requireKey(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
    }

    static String getDetails(String key) {
        requireKey(key);
        return "data for " + key;
    }

    private static final class HandledLookup {
        String getDetails(String key) {
            try {
                requireKey(key);
                return "data for " + key;
            } catch (NullPointerException exception) {
                return "Перехват внутри getDetails: " + exception.getMessage();
            }
        }
    }

    public static void main(String[] args) {
        try {
            getDetails(null);
        } catch (NullPointerException exception) {
            System.out.println("Выброшено исключение: " + exception.getMessage());
        }
        System.out.println(new HandledLookup().getDetails(null));
    }
}
