package ru.beletskiy.zorina.pr02.shop;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import ru.beletskiy.part4.computer.Brand;
import ru.beletskiy.part4.computer.Computer;
import ru.beletskiy.zorina.pr02.printing.Printable;

public final class Shop implements Printable, Catalog {
    private final String name;
    private final Map<Integer, Entry> inventory = new LinkedHashMap<>();
    private int nextId = 1;

    public Shop(String name) {
        this.name = Objects.requireNonNull(name);
    }

    @Override public int add(Computer computer) {
        Objects.requireNonNull(computer);
        int id = nextId++;
        inventory.put(id, new Entry(id, computer));
        return id;
    }

    @Override public boolean remove(int id) {
        return inventory.remove(id) != null;
    }

    @Override public List<Entry> find(Brand brand, int minimumRam, int minimumCores) {
        if (minimumRam < 0 || minimumCores < 0) {
            throw new IllegalArgumentException("Минимальные требования должны быть неотрицательными.");
        }
        return inventory.values().stream()
                .filter(entry -> brand == null || entry.computer().getBrand() == brand)
                .filter(entry -> entry.computer().canRunWithAtLeast(minimumRam, minimumCores))
                .toList();
    }

    @Override public void print() {
        System.out.println("Магазин «" + name + "». Позиций: " + inventory.size());
        inventory.values().forEach(Shop::printEntry);
    }

    static void printEntry(Entry entry) {
        System.out.println("#" + entry.id() + " " + entry.computer());
    }
}
