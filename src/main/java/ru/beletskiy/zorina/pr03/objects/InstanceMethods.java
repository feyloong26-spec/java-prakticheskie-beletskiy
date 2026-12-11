package ru.beletskiy.zorina.pr03.objects;

import ru.beletskiy.part3.shapes.Circle;

public final class InstanceMethods {
    private final Circle circle = new Circle();

    void method1() {
        method2(circle);
    }

    private static void method2(Circle circle) {
        System.out.printf("Площадь круга: %.3f%n", circle.getArea());
    }

    public static void main(String[] args) {
        System.out.println("Из static-метода к членам экземпляра обращаются через объект.");
        System.out.println("Метод экземпляра может вызывать static-метод и читать static-поле.");
        new InstanceMethods().method1();
    }
}
