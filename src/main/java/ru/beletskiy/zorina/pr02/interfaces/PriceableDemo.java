package ru.beletskiy.zorina.pr02.interfaces;

import java.util.Locale;

public final class PriceableDemo {
    private record Ticket(double price) implements Priceable {
        @Override public double getPrice() { return price; }
    }

    private record Service(double rate, int hours) implements Priceable {
        @Override public double getPrice() { return rate * hours; }
    }

    public static void main(String[] args) {
        Priceable[] objects = {new Ticket(450), new Service(700, 2)};
        for (Priceable object : objects) {
            System.out.printf(Locale.ROOT, "%s: %.2f руб.%n",
                    object.getClass().getSimpleName(), object.getPrice());
        }
    }
}
