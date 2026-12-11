package ru.beletskiy.zorina.pr06;

import java.nio.file.StandardOpenOption;

public final class ReplaceText {
    public static void main(String[] args) {
        TextFiles.readAndWrite(args, "Содержимое заменено:",
                StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
    }
}
