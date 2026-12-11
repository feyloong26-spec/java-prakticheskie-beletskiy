package ru.beletskiy.zorina.pr02.text;

import java.util.ArrayDeque;
import java.util.Deque;

public final class UndoStringBuilder extends DelegatingBuilder<UndoStringBuilder> {
    private final Deque<Runnable> undoCommands = new ArrayDeque<>();

    public UndoStringBuilder() {
        this("");
    }

    public UndoStringBuilder(String text) {
        super(text);
    }

    @Override UndoStringBuilder self() { return this; }

    @Override void changed(String before, String after) {
        undoCommands.push(() -> restore(before));
    }

    public boolean undo() {
        Runnable command = undoCommands.pollFirst();
        if (command == null) {
            return false;
        }
        command.run();
        return true;
    }

    public static void main(String[] args) {
        UndoStringBuilder text = new UndoStringBuilder("Java");
        text.append(" 17").insert(0, "Язык ");
        System.out.println("После изменений: " + text);
        text.undo();
        System.out.println("После первого undo: " + text);
        text.undo();
        System.out.println("После второго undo: " + text);
        System.out.println("Есть ещё операция для отмены: " + text.undo());
    }
}
