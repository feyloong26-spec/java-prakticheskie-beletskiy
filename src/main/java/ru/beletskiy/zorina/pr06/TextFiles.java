package ru.beletskiy.zorina.pr06;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Scanner;

final class TextFiles {
    private TextFiles() {}

    static Path path(String[] args) {
        return Path.of(args.length == 0 ? "practice6.txt" : args[0]);
    }

    static String read(Path path) throws IOException {
        return Files.readString(path, StandardCharsets.UTF_8);
    }

    static void write(Path path, String text, OpenOption... options) throws IOException {
        Files.writeString(path, text, StandardCharsets.UTF_8, options);
    }

    static void readAndWrite(String[] args, String confirmation, OpenOption... options) {
        try {
            Path path = path(args);
            System.out.print("Введите текст: ");
            Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
            if (scanner.hasNextLine()) {
                write(path, scanner.nextLine(), options);
                System.out.println(confirmation + " " + path.toAbsolutePath());
            }
        } catch (IOException | InvalidPathException exception) {
            System.out.println("Ошибка работы с файлом: " + exception.getMessage());
        }
    }
}
