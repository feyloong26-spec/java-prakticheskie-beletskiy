package ru.beletskiy.zorina.pr02.text;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public final class ObservableStringBuilder extends DelegatingBuilder<ObservableStringBuilder> {
    public record Change(String previous, String current) {}

    private final List<Consumer<Change>> listeners = new ArrayList<>();

    public ObservableStringBuilder() {
        this("");
    }

    public ObservableStringBuilder(String text) {
        super(text);
    }

    @Override ObservableStringBuilder self() { return this; }

    public void addListener(Consumer<Change> listener) {
        listeners.add(Objects.requireNonNull(listener));
    }

    public boolean removeListener(Consumer<Change> listener) {
        return listeners.remove(listener);
    }

    @Override void changed(String before, String after) {
        Change change = new Change(before, after);
        // Список подписчиков фиксируется на момент рассылки.
        for (Consumer<Change> listener : List.copyOf(listeners)) {
            listener.accept(change);
        }
    }

    public static void main(String[] args) {
        ObservableStringBuilder text = new ObservableStringBuilder("Java");
        Consumer<Change> first = change -> System.out.println(
                "Наблюдатель 1: " + change.previous() + " → " + change.current());
        text.addListener(first);
        text.addListener(change -> System.out.println(
                "Наблюдатель 2: длина = " + change.current().length()));
        text.append(" 17");
        text.removeListener(first);
        text.delete(4, text.length());
    }
}
