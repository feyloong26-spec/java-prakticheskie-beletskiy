package ru.beletskiy.zorina.pr04.recursion;

import java.util.Scanner;

public final class Primality {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLong()) {
            System.out.println(PrimeNumbers.isPrime(scanner.nextLong()) ? "YES" : "NO");
        }
    }
}
