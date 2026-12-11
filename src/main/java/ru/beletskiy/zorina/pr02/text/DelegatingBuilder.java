package ru.beletskiy.zorina.pr02.text;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.IntStream;

abstract class DelegatingBuilder<T extends DelegatingBuilder<T>>
        implements Appendable, CharSequence, Comparable<T> {
    private final StringBuilder value;

    DelegatingBuilder(String initialText) {
        value = new StringBuilder(initialText);
    }

    abstract T self();
    abstract void changed(String before, String after);

    private T edit(Consumer<StringBuilder> operation) {
        String before = value.toString();
        operation.accept(value);
        String after = value.toString();
        if (!before.equals(after)) {
            changed(before, after);
        }
        return self();
    }

    final void restore(String text) {
        value.replace(0, value.length(), text);
    }

    @Override public final T append(CharSequence text) { return edit(b -> b.append(sequence(text))); }
    @Override public final T append(CharSequence text, int start, int end) {
        return edit(b -> b.append(sequence(text), start, end));
    }
    @Override public final T append(char symbol) { return edit(b -> b.append(symbol)); }
    public final T append(Object object) { return append(String.valueOf(object)); }
    public final T append(String text) { return edit(b -> b.append(text)); }
    public final T append(StringBuffer buffer) { return edit(b -> b.append(buffer)); }
    public final T append(char[] array) { return edit(b -> b.append(array)); }
    public final T append(char[] array, int offset, int count) {
        return edit(b -> b.append(array, offset, count));
    }
    public final T append(boolean flag) { return edit(b -> b.append(flag)); }
    public final T append(int number) { return edit(b -> b.append(number)); }
    public final T append(long number) { return edit(b -> b.append(number)); }
    public final T append(float number) { return edit(b -> b.append(number)); }
    public final T append(double number) { return edit(b -> b.append(number)); }
    public final T appendCodePoint(int codePoint) { return edit(b -> b.appendCodePoint(codePoint)); }

    public final T insert(int index, Object object) { return insert(index, String.valueOf(object)); }
    public final T insert(int index, String text) { return edit(b -> b.insert(index, text)); }
    public final T insert(int index, char[] array) { return edit(b -> b.insert(index, array)); }
    public final T insert(int index, char[] array, int offset, int length) {
        return edit(b -> b.insert(index, array, offset, length));
    }
    public final T insert(int index, CharSequence text) { return edit(b -> b.insert(index, sequence(text))); }
    public final T insert(int index, CharSequence text, int start, int end) {
        return edit(b -> b.insert(index, sequence(text), start, end));
    }
    public final T insert(int index, boolean flag) { return edit(b -> b.insert(index, flag)); }
    public final T insert(int index, char symbol) { return edit(b -> b.insert(index, symbol)); }
    public final T insert(int index, int number) { return edit(b -> b.insert(index, number)); }
    public final T insert(int index, long number) { return edit(b -> b.insert(index, number)); }
    public final T insert(int index, float number) { return edit(b -> b.insert(index, number)); }
    public final T insert(int index, double number) { return edit(b -> b.insert(index, number)); }

    public final T delete(int start, int end) { return edit(b -> b.delete(start, end)); }
    public final T deleteCharAt(int index) { return edit(b -> b.deleteCharAt(index)); }
    public final T replace(int start, int end, String text) { return edit(b -> b.replace(start, end, text)); }
    public final T reverse() { return edit(StringBuilder::reverse); }
    public final void setCharAt(int index, char symbol) { edit(b -> b.setCharAt(index, symbol)); }
    public final void setLength(int length) { edit(b -> b.setLength(length)); }
    public final void ensureCapacity(int minimum) { value.ensureCapacity(minimum); }
    public final void trimToSize() { value.trimToSize(); }

    @Override public final int length() { return value.length(); }
    @Override public final char charAt(int index) { return value.charAt(index); }
    @Override public final CharSequence subSequence(int start, int end) { return value.subSequence(start, end); }
    @Override public final IntStream chars() { return value.chars(); }
    @Override public final IntStream codePoints() { return value.codePoints(); }
    @Override public final String toString() { return value.toString(); }
    @Override public final int compareTo(T other) {
        DelegatingBuilder<?> builder = Objects.requireNonNull(other);
        return value.compareTo(builder.value);
    }
    public final int capacity() { return value.capacity(); }
    public final int codePointAt(int index) { return value.codePointAt(index); }
    public final int codePointBefore(int index) { return value.codePointBefore(index); }
    public final int codePointCount(int start, int end) { return value.codePointCount(start, end); }
    public final int offsetByCodePoints(int index, int offset) { return value.offsetByCodePoints(index, offset); }
    public final void getChars(int start, int end, char[] destination, int offset) {
        value.getChars(start, end, destination, offset);
    }
    public final int indexOf(String text) { return value.indexOf(text); }
    public final int indexOf(String text, int start) { return value.indexOf(text, start); }
    public final int lastIndexOf(String text) { return value.lastIndexOf(text); }
    public final int lastIndexOf(String text, int start) { return value.lastIndexOf(text, start); }
    public final String substring(int start) { return value.substring(start); }
    public final String substring(int start, int end) { return value.substring(start, end); }

    private CharSequence sequence(CharSequence text) {
        // Снимок нужен, если изменяемый буфер одновременно передали как источник текста.
        return text == this ? value.toString() : text;
    }
}
