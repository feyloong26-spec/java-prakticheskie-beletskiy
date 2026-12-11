package ru.beletskiy.zorina.pr02.shop;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Locale;
import ru.beletskiy.part4.computer.Brand;
import ru.beletskiy.part4.computer.Computer;
import ru.beletskiy.part4.computer.Memory;
import ru.beletskiy.part4.computer.Monitor;
import ru.beletskiy.part4.computer.Processor;

public final class ComputerStore {
    private static String read(BufferedReader input, String prompt) throws IOException {
        System.out.print(prompt);
        String text = input.readLine();
        if (text == null) {
            throw new EOFException();
        }
        return text.strip();
    }

    private static int integer(BufferedReader input, String prompt) throws IOException {
        return Integer.parseInt(read(input, prompt));
    }

    private static double positiveDecimal(BufferedReader input, String prompt) throws IOException {
        double value = Double.parseDouble(read(input, prompt).replace(',', '.'));
        if (!(value > 0) || !Double.isFinite(value)) {
            throw new IllegalArgumentException("Введите положительное конечное число.");
        }
        return value;
    }

    private static Brand brand(String text) {
        return Brand.valueOf(text.toUpperCase(Locale.ROOT));
    }

    private static Computer computer(BufferedReader input) throws IOException {
        Brand brand = brand(read(input, "Марка " + Arrays.toString(Brand.values()) + ": "));
        String model = read(input, "Модель процессора: ");
        if (model.isBlank()) {
            throw new IllegalArgumentException("Укажите модель процессора.");
        }
        Processor processor = new Processor(model, integer(input, "Число ядер: "),
                positiveDecimal(input, "Частота, ГГц: "));
        Memory memory = new Memory(integer(input, "ОЗУ, ГБ: "), integer(input, "Накопитель, ГБ: "));
        Monitor monitor = new Monitor(positiveDecimal(input, "Диагональ экрана: "),
                integer(input, "Ширина экрана, пиксели: "), integer(input, "Высота экрана, пиксели: "));
        return new Computer(brand, processor, memory, monitor);
    }

    private static void search(BufferedReader input, Catalog catalog) throws IOException {
        String text = read(input, "Марка или пустая строка для любой: ");
        int ram = integer(input, "Минимум ОЗУ, ГБ: ");
        int cores = integer(input, "Минимум ядер: ");
        var matches = catalog.find(text.isBlank() ? null : brand(text), ram, cores);
        if (matches.isEmpty()) {
            System.out.println("По заданным параметрам ничего не найдено.");
        } else {
            matches.forEach(Shop::printEntry);
        }
    }

    public static void main(String[] args) throws IOException {
        Shop shop = new Shop("Компьютерная техника");
        Catalog catalog = shop;
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            try {
                String command = read(input, "1 — добавить, 2 — удалить, 3 — поиск, 4 — список, 0 — выход: ");
                switch (command) {
                    case "1" -> System.out.println("Добавлен компьютер #" + catalog.add(computer(input)));
                    case "2" -> System.out.println(catalog.remove(integer(input, "Номер позиции: "))
                            ? "Позиция удалена." : "Позиция не найдена.");
                    case "3" -> search(input, catalog);
                    case "4" -> shop.print();
                    case "0" -> { return; }
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (EOFException exception) {
                return;
            } catch (IllegalArgumentException exception) {
                System.out.println("Ошибка ввода: " + exception.getMessage());
            }
        }
    }
}
