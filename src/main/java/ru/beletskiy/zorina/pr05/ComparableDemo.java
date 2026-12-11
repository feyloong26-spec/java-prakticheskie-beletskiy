package ru.beletskiy.zorina.pr05;

public final class ComparableDemo {
    public static void main(String[] args) {
        Student[] students = Student.example();
        Student first = students[0];
        Student second = students[1];
        System.out.println(first.idNumber() + " и " + second.idNumber()
                + ": " + first.compareTo(second));
        System.out.println(second.idNumber() + " и " + first.idNumber()
                + ": " + second.compareTo(first));
        System.out.println("Одинаковые номера: "
                + first.compareTo(new Student(first.idNumber(), "Другой студент", 5)));
    }
}
