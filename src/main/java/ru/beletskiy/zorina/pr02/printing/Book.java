package ru.beletskiy.zorina.pr02.printing;

public final class Book extends ru.beletskiy.part4.objects.Book implements Printable {
    public Book(String title, String author) {
        super(title, author);
    }

    @Override public void print() {
        System.out.println("Книга: " + this);
    }

    public static void printBooks(Printable[] items) {
        for (Printable item : items) {
            if (item instanceof Book book) {
                System.out.println(book.getTitle());
            }
        }
    }
}
