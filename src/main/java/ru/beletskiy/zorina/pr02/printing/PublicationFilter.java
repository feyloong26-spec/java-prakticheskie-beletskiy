package ru.beletskiy.zorina.pr02.printing;

public final class PublicationFilter {
    public static void main(String[] args) {
        Printable[] items = PrintingDemo.publications();
        System.out.println("Только журналы:");
        Magazine.printMagazines(items);
        System.out.println("Только книги:");
        Book.printBooks(items);
    }
}
