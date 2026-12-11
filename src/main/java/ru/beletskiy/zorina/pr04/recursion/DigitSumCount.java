package ru.beletskiy.zorina.pr04.recursion;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public final class DigitSumCount {
    private record State(int positions, int sum) {}

    static BigInteger count(int digits, int sum) {
        if (digits < 1 || sum < 0) {
            throw new IllegalArgumentException("Длина должна быть положительной, сумма — неотрицательной.");
        }
        if (sum == 0 || sum > 9L * digits) {
            return BigInteger.ZERO;
        }

        Map<State, BigInteger> memo = new HashMap<>();
        BigInteger total = BigInteger.ZERO;
        // В первой позиции ноль запрещён. На остальных позициях допустимы цифры 0–9.
        for (int firstDigit = 1; firstDigit <= Math.min(9, sum); firstDigit++) {
            total = total.add(countSuffix(digits - 1, sum - firstDigit, memo));
        }
        return total;
    }

    private static BigInteger countSuffix(int positions, int sum, Map<State, BigInteger> memo) {
        if (sum < 0 || sum > 9L * positions) {
            return BigInteger.ZERO;
        }
        sum = (int) Math.min(sum, 9L * positions - sum);
        if (sum == 0 || positions == 1) {
            return BigInteger.ONE;
        }

        State state = new State(positions, sum);
        BigInteger cached = memo.get(state);
        if (cached != null) {
            return cached;
        }

        BigInteger result = BigInteger.ZERO;
        int leftPositions = positions / 2;
        int rightPositions = positions - leftPositions;
        long minimum = Math.max(0, sum - 9L * rightPositions);
        long maximum = Math.min(sum, 9L * leftPositions);
        // Распределяем сумму между половинами, чтобы глубина рекурсии была логарифмической.
        for (long leftSum = minimum; leftSum <= maximum; leftSum++) {
            BigInteger left = countSuffix(leftPositions, (int) leftSum, memo);
            BigInteger right = countSuffix(rightPositions, sum - (int) leftSum, memo);
            result = result.add(left.multiply(right));
        }
        memo.put(state, result);
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int digits = scanner.nextInt();
        if (scanner.hasNextInt()) {
            try {
                System.out.println(count(digits, scanner.nextInt()));
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
}
