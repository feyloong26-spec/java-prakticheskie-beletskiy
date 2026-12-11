package ru.beletskiy.zorina.pr04.recursion;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public final class PrimeFactorization {
    static List<Long> factorize(long number) {
        if (number < 2) {
            throw new IllegalArgumentException("Введите натуральное число больше 1.");
        }
        List<Long> factors = new ArrayList<>();
        split(number, factors);
        factors.sort(Long::compare);
        return factors;
    }

    private static void split(long number, List<Long> factors) {
        if (PrimeNumbers.isPrime(number)) {
            factors.add(number);
            return;
        }
        long divisor = findDivisor(number);
        split(divisor, factors);
        split(number / divisor, factors);
    }

    private static long findDivisor(long number) {
        if (number % 2 == 0) {
            return 2;
        }
        if (number % 3 == 0) {
            return 3;
        }

        BigInteger modulus = BigInteger.valueOf(number);
        ThreadLocalRandom random = ThreadLocalRandom.current();
        // Метод Полларда rho ищет столкновение по модулю неизвестного простого делителя.
        for (int attempt = 0; attempt < 24; attempt++) {
            BigInteger constant = BigInteger.valueOf(random.nextLong(1, number));
            BigInteger slow = BigInteger.valueOf(random.nextLong(1, number));
            BigInteger fast = slow;
            for (int step = 0; step < 200_000; step++) {
                slow = advance(slow, constant, modulus);
                fast = advance(advance(fast, constant, modulus), constant, modulus);
                BigInteger divisor = slow.subtract(fast).gcd(modulus);
                if (divisor.equals(modulus)) {
                    break;
                }
                if (!divisor.equals(BigInteger.ONE)) {
                    return divisor.longValueExact();
                }
            }
        }

        // После неудачных попыток перебор гарантирует получение делителя составного числа.
        for (long divisor = 5; divisor <= number / divisor; divisor += 6) {
            if (number % divisor == 0) {
                return divisor;
            }
            if (number % (divisor + 2) == 0) {
                return divisor + 2;
            }
        }
        throw new IllegalStateException("Для составного числа делитель не найден.");
    }

    private static BigInteger advance(BigInteger value, BigInteger constant, BigInteger modulus) {
        return value.multiply(value).add(constant).mod(modulus);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLong()) {
            try {
                String result = factorize(scanner.nextLong()).stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(" "));
                System.out.println(result);
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
}
