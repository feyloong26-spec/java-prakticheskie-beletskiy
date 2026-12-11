package ru.beletskiy.zorina.pr06;

import java.nio.file.StandardOpenOption;

public final class AppendText {
    public static void main(String[] args) {
        TextFiles.readAndWrite(args, "Текст добавлен:", StandardOpenOption.APPEND);
    }
}
