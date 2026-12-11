package ru.beletskiy.zorina.pr06;

import java.io.IOException;
import java.nio.file.InvalidPathException;

public final class ReadText {
    public static void main(String[] args) {
        try {
            System.out.print(TextFiles.read(TextFiles.path(args)));
        } catch (IOException | InvalidPathException exception) {
            System.out.println("Ошибка чтения: " + exception.getMessage());
        }
    }
}
