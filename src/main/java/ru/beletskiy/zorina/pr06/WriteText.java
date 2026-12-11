package ru.beletskiy.zorina.pr06;

import java.nio.file.StandardOpenOption;

public final class WriteText {
    public static void main(String[] args) {
        TextFiles.readAndWrite(args, "Записан новый файл:",
                StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
    }
}
