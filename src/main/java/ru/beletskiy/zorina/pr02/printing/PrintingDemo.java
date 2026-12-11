package ru.beletskiy.zorina.pr02.printing;

import ru.beletskiy.zorina.pr02.shop.Shop;

public final class PrintingDemo {
    static Printable[] publications() {
        return new Printable[]{new Book("Герой нашего времени", "М. Ю. Лермонтов"),
                new Magazine("Наука и жизнь"), new Book("Капитанская дочка", "А. С. Пушкин")};
    }

    public static void main(String[] args) {
        for (Printable item : publications()) {
            item.print();
        }
        Printable shop = new Shop("Компьютерная техника");
        shop.print();
    }
}
