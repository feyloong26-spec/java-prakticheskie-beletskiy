package ru.beletskiy.zorina.pr06;

public final class DynamicArrayDemo {
    public static void main(String[] args) {
        DynamicArray<String> list = new DynamicArray<>();
        list.add("А");
        list.add("Б");
        list.add("В");
        list.add("Г");
        list.add(1, "Д");
        System.out.println("После расширения массива и вставки: " + list);
        System.out.println("Заменён элемент: " + list.set(2, "Е"));
        System.out.println("Удалён элемент: " + list.remove(0));
        for (String item : list) {
            System.out.println(item);
        }
        System.out.println("Размер: " + list.size());
        list.clear();
        System.out.println("После очистки список пуст: " + list.isEmpty());
    }
}
