package ru.beletskiy.zorina.pr03.swing;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JPanel;

public final class RandomShapes {
    private static final int WIDTH = 640;
    private static final int HEIGHT = 420;
    private static final int COUNT = 20;

    abstract static class Shape {
        final Color color;
        final int x;
        final int y;
        final int size;

        Shape(Color color, int x, int y, int size) {
            this.color = color;
            this.x = x;
            this.y = y;
            this.size = size;
        }

        final void draw(Graphics2D pen) {
            pen.setColor(color);
            paint(pen);
        }

        abstract void paint(Graphics2D pen);
    }

    private static final class Circle extends Shape {
        Circle(Color color, int x, int y, int size) {
            super(color, x, y, size);
        }

        @Override void paint(Graphics2D pen) {
            pen.fillOval(x, y, size, size);
        }
    }

    private static final class Rectangle extends Shape {
        Rectangle(Color color, int x, int y, int size) {
            super(color, x, y, size);
        }

        @Override void paint(Graphics2D pen) {
            pen.fillRect(x, y, size, size * 2 / 3);
        }
    }

    static List<Shape> createShapes(Random random) {
        List<Shape> figures = new ArrayList<>(COUNT);
        for (int index = 0; index < COUNT; index++) {
            int size = 24 + random.nextInt(60);
            int x = random.nextInt(WIDTH - size + 1);
            int y = random.nextInt(HEIGHT - size + 1);
            Color color = Color.getHSBColor(random.nextFloat(), 0.72f, 0.86f);
            figures.add(random.nextBoolean()
                    ? new Circle(color, x, y, size)
                    : new Rectangle(color, x, y, size));
        }
        return figures;
    }

    @SuppressWarnings("serial")
    static final class Drawing extends JPanel {
        private final List<Shape> figures;

        Drawing(List<Shape> figures) {
            this.figures = List.copyOf(figures);
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(RandomShapes.WIDTH, RandomShapes.HEIGHT));
        }

        @Override protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D pen = (Graphics2D) graphics.create();
            try {
                pen.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                for (Shape figure : figures) {
                    figure.draw(pen);
                }
            } finally {
                pen.dispose();
            }
        }
    }

    public static void main(String[] args) {
        SwingApp.open("20 случайных фигур", () -> new Drawing(createShapes(new Random())));
    }
}
