package ru.beletskiy.zorina.pr06;

import java.util.LinkedList;
import java.util.List;

public final class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> towns = new LinkedList<>(List.of("Тула", "Омск"));
        towns.addFirst("Москва");
        towns.addLast("Пермь");
        System.out.println("После добавления с двух концов: " + towns);
        System.out.println("Голова очереди: " + towns.peek());
        System.out.println("Получен из очереди: " + towns.poll());
        towns.offer("Уфа");
        System.out.println("Взят с конца: " + towns.pollLast());
        towns.set(0, "Казань");
        System.out.println("Список по индексам: " + towns.get(0) + ", " + towns.get(1));
        System.out.println("Итог (" + towns.size() + "): " + towns);
    }
}
