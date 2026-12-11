package ru.beletskiy.zorina.pr03.objects;

import java.util.Random;
import ru.beletskiy.part3.shapes.Circle;

public final class LargestCircle {
    static Circle largest(Circle[] circles) {
        if (circles.length == 0) {
            throw new IllegalArgumentException("Нужен хотя бы один круг.");
        }
        Circle largest = circles[0];
        for (Circle circle : circles) {
            if (circle.getArea() > largest.getArea()) {
                largest = circle;
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        Random random = new Random();
        Circle[] circles = new Circle[5];
        for (int index = 0; index < circles.length; index++) {
            circles[index] = new Circle(1 + random.nextInt(20));
            System.out.printf("Радиус %.1f, площадь %.2f%n",
                    circles[index].getRadius(), circles[index].getArea());
        }
        Circle result = largest(circles);
        System.out.printf("Круг с наибольшей площадью: радиус %.1f, площадь %.2f%n",
                result.getRadius(), result.getArea());
    }
}
