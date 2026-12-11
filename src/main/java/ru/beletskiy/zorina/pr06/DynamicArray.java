package ru.beletskiy.zorina.pr06;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Objects;
import java.util.RandomAccess;

public final class DynamicArray<E> extends AbstractList<E> implements RandomAccess {
    private Object[] elements = new Object[0];
    private int size;

    @Override public int size() {
        return size;
    }

    @Override public E get(int index) {
        Objects.checkIndex(index, size);
        return element(index);
    }

    @Override public E set(int index, E value) {
        E previous = get(index);
        elements[index] = value;
        return previous;
    }

    @Override public void add(int index, E value) {
        Objects.checkIndex(index, size + 1);
        if (size == elements.length) {
            int newCapacity = size == 0 ? 4 : Math.addExact(size, Math.max(size / 2, 1));
            elements = Arrays.copyOf(elements, newCapacity);
        }
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = value;
        size++;
        modCount++;
    }

    @Override public E remove(int index) {
        E previous = get(index);
        System.arraycopy(elements, index + 1, elements, index, size - index - 1);
        elements[--size] = null;
        modCount++;
        return previous;
    }

    @Override public void clear() {
        if (size > 0) {
            Arrays.fill(elements, 0, size, null);
            size = 0;
            modCount++;
        }
    }

    @SuppressWarnings("unchecked")
    private E element(int index) {
        return (E) elements[index];
    }
}
