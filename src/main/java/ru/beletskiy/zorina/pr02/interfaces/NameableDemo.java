package ru.beletskiy.zorina.pr02.interfaces;

public final class NameableDemo {
    private record Planet(String name) implements Nameable {
        @Override public String getName() { return name; }
    }

    private record Pet(String name) implements Nameable {
        @Override public String getName() { return name; }
    }

    public static void main(String[] args) {
        Nameable[] objects = {new Planet("Марс"), new Pet("Барсик")};
        for (Nameable object : objects) {
            System.out.println(object.getName());
        }
    }
}
