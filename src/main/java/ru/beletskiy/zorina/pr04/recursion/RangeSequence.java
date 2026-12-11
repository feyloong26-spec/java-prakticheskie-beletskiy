package ru.beletskiy.zorina.pr04.recursion;

import java.io.PrintWriter;
import java.util.Scanner;

public final class RangeSequence {
    static void writeRange(int first, int last, PrintWriter output) {
        writeSegment(first, last, first <= last ? 1 : -1, output);
        output.println();
        output.flush();
    }

    // Деление отрезка пополам сохраняет порядок и уменьшает глубину стека.
    private static void writeSegment(long first, long last, int step, PrintWriter output) {
        if (first == last) {
            output.print(first);
            return;
        }
        long middle = first + (last - first) / 2;
        writeSegment(first, middle, step, output);
        output.print(' ');
        writeSegment(middle + step, last, step, output);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int first = scanner.nextInt();
        if (scanner.hasNextInt()) {
            writeRange(first, scanner.nextInt(), new PrintWriter(System.out));
        }
    }
}
