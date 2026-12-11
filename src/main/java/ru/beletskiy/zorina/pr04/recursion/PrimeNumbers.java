package ru.beletskiy.zorina.pr04.recursion;

import java.math.BigInteger;

final class PrimeNumbers {
    // Первые 12 простых оснований достаточны для детерминированной проверки в диапазоне long.
    private static final int[] BASES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37};

    private PrimeNumbers() {}

    static boolean isPrime(long number) {
        if (number < 2) {
            return false;
        }
        for (int base : BASES) {
            if (number % base == 0) {
                return number == base;
            }
        }

        BigInteger modulus = BigInteger.valueOf(number);
        BigInteger previous = modulus.subtract(BigInteger.ONE);
        int powersOfTwo = previous.getLowestSetBit();
        BigInteger odd = previous.shiftRight(powersOfTwo);
        for (int base : BASES) {
            BigInteger residue = BigInteger.valueOf(base).modPow(odd, modulus);
            if (!residue.equals(BigInteger.ONE)
                    && !reachesMinusOne(residue, powersOfTwo - 1, modulus, previous)) {
                return false;
            }
        }
        return true;
    }

    private static boolean reachesMinusOne(BigInteger residue, int remaining,
            BigInteger modulus, BigInteger minusOne) {
        if (residue.equals(minusOne)) {
            return true;
        }
        if (remaining == 0 || residue.equals(BigInteger.ONE)) {
            return false;
        }
        BigInteger square = residue.multiply(residue).mod(modulus);
        return reachesMinusOne(square, remaining - 1, modulus, minusOne);
    }
}
