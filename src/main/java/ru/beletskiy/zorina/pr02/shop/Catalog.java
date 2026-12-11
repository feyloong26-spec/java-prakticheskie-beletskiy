package ru.beletskiy.zorina.pr02.shop;

import java.util.List;
import ru.beletskiy.part4.computer.Brand;
import ru.beletskiy.part4.computer.Computer;

public interface Catalog {
    record Entry(int id, Computer computer) {}

    int add(Computer computer);
    boolean remove(int id);
    List<Entry> find(Brand brand, int minimumRam, int minimumCores);
}
