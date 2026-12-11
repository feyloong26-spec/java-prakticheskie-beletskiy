package ru.beletskiy.zorina.pr03.swing;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JScrollPane;

public final class ImageViewer {
    static BufferedImage loadImage(Path path) throws IOException {
        try (var input = Files.newInputStream(path)) {
            BufferedImage image = ImageIO.read(input);
            if (image == null) {
                throw new IOException("Формат изображения не поддерживается.");
            }
            return image;
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Передайте путь к изображению одним аргументом.");
            return;
        }

        try {
            BufferedImage image = loadImage(Path.of(args[0]));
            SwingApp.open("Изображение", () ->
                    new JScrollPane(new JLabel(new ImageIcon(image))));
        } catch (IOException | InvalidPathException exception) {
            System.out.println("Не удалось открыть изображение: " + exception.getMessage());
        }
    }
}
