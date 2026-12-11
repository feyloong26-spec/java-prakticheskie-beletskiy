package ru.beletskiy.zorina.pr05;

import java.util.Arrays;
import java.util.List;

public final class MergeStudentLists {
    static List<Student> sortTogether(List<Student> first, List<Student> second) {
        Student[] students = new Student[first.size() + second.size()];
        int index = 0;
        for (Student student : first) {
            students[index++] = student;
        }
        for (Student student : second) {
            students[index++] = student;
        }
        mergeSort(students, new Student[students.length], 0, students.length);
        return List.of(students);
    }

    private static void mergeSort(Student[] students, Student[] buffer, int start, int end) {
        if (end - start < 2) {
            return;
        }
        int middle = start + (end - start) / 2;
        mergeSort(students, buffer, start, middle);
        mergeSort(students, buffer, middle, end);

        int left = start;
        int right = middle;
        for (int target = start; target < end; target++) {
            if (right == end || (left < middle && students[left].compareTo(students[right]) <= 0)) {
                buffer[target] = students[left++];
            } else {
                buffer[target] = students[right++];
            }
        }
        System.arraycopy(buffer, start, students, start, end - start);
    }

    public static void main(String[] args) {
        List<Student> first = Arrays.asList(Student.example());
        List<Student> second = List.of(new Student(106, "Соколова", 4.3),
                new Student(105, "Орлов", 4.6));
        sortTogether(first, second).forEach(System.out::println);
    }
}
