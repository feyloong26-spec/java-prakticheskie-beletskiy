package ru.beletskiy.zorina.pr03.swing;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.Timer;

public final class FrameAnimation {
    static final int WIDTH = 320;
    static final int HEIGHT = 160;
    static final int FRAME_COUNT = 16;
    private static final int BALL_SIZE = 32;

    static BufferedImage spriteSheet() {
        BufferedImage sheet = new BufferedImage(WIDTH * FRAME_COUNT, HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D pen = sheet.createGraphics();
        try {
            pen.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            for (int frame = 0; frame < FRAME_COUNT; frame++) {
                int left = frame * WIDTH;
                int x = left + 16 + frame * (WIDTH - 32 - BALL_SIZE) / (FRAME_COUNT - 1);
                int y = 104 - (int) (66 * Math.sin(Math.PI * frame / (FRAME_COUNT - 1)));
                pen.setColor(new Color(232, 242, 249));
                pen.fillRect(left, 0, WIDTH, HEIGHT);
                pen.setColor(new Color(99, 130, 151));
                pen.drawLine(left, 137, left + WIDTH - 1, 137);
                pen.setColor(new Color(203, 82, 39));
                pen.fillOval(x, y, BALL_SIZE, BALL_SIZE);
            }
        } finally {
            pen.dispose();
        }
        return sheet;
    }

    static List<BufferedImage> frames() {
        BufferedImage sheet = spriteSheet();
        List<BufferedImage> images = new ArrayList<>(FRAME_COUNT);
        for (int index = 0; index < FRAME_COUNT; index++) {
            images.add(sheet.getSubimage(index * WIDTH, 0, WIDTH, HEIGHT));
        }
        return images;
    }

    @SuppressWarnings("serial")
    static final class AnimationPanel extends JPanel {
        private final List<BufferedImage> frames;
        private final Timer timer;
        private int index;

        AnimationPanel(List<BufferedImage> frames) {
            this.frames = List.copyOf(frames);
            setPreferredSize(new Dimension(FrameAnimation.WIDTH, FrameAnimation.HEIGHT));
            timer = new Timer(75, event -> nextFrame());
        }

        void nextFrame() {
            index = (index + 1) % frames.size();
            repaint();
        }

        @Override public void addNotify() {
            super.addNotify();
            timer.start();
        }

        @Override public void removeNotify() {
            timer.stop();
            super.removeNotify();
        }

        @Override protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            graphics.drawImage(frames.get(index), 0, 0, null);
        }
    }

    public static void main(String[] args) {
        SwingApp.open("Покадровая анимация", () -> new AnimationPanel(frames()));
    }
}
