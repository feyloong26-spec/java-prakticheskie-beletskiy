package ru.beletskiy.zorina.pr05;

import java.util.Arrays;

public final class InsertionSortStudents {
    static void sort(Student[] iDNumber) {
        for (int index = 1; index < iDNumber.length; index++) {
            Student current = iDNumber[index];
            int position = index;
            while (position > 0 && iDNumber[position - 1].compareTo(current) > 0) {
                iDNumber[position] = iDNumber[position - 1];
                position--;
            }
            iDNumber[position] = current;
        }
    }

    public static void main(String[] args) {
        Student[] iDNumber = Student.example();
        sort(iDNumber);
        Arrays.stream(iDNumber).forEach(System.out::println);
    }
}
