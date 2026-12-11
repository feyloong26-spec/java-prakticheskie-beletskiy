package ru.beletskiy.zorina.pr02.interfaces;

import ru.beletskiy.part3.movable.Movable;
import ru.beletskiy.part3.movable.MovableRectangle;

public final class MovementDemo {
    public static void main(String[] args) {
        MovableRectangle rectangle = new MovableRectangle(1, 2, 8, 9, 2, 3);
        Movable figure = rectangle;
        System.out.println("До движения: " + rectangle);
        figure.moveRight();
        figure.moveDown();
        System.out.println("После движения: " + rectangle);
        System.out.println("SpeedTest(): " + rectangle.SpeedTest());
    }
}
