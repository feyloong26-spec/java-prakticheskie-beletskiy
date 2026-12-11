package ru.beletskiy.zorina.pr03.objects;

import ru.beletskiy.part1.Part1Demo;

public final class StaticKeywords {
    private final int count;

    public StaticKeywords(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public static long factorial(int number) {
        return Part1Demo.factorial(number);
    }

    public static void main(String[] args) {
        System.out.println("main — static. getCount — метод экземпляра. factorial может быть static.");
        System.out.println("count = " + new StaticKeywords(3).getCount());
        System.out.println("5! = " + factorial(5));
    }
}
