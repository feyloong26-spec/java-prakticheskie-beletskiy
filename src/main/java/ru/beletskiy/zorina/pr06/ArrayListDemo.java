package ru.beletskiy.zorina.pr06;

import java.util.ArrayList;
import java.util.List;

public final class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>(List.of("Москва", "Казань", "Тула"));
        cities.add("Пермь");
        cities.add(1, "Омск");
        System.out.println("После добавления: " + cities);
        System.out.println("Элемент с индексом 2: " + cities.get(2));
        cities.set(1, "Уфа");
        System.out.println("Есть Тула: " + cities.contains("Тула"));
        cities.remove("Тула");
        System.out.println("Удалён первый город: " + cities.remove(0));
        System.out.println("Список (" + cities.size() + "):");
        for (String city : cities) {
            System.out.println(city);
        }
    }
}
