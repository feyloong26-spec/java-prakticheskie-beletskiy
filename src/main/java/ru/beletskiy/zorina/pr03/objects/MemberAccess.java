package ru.beletskiy.zorina.pr03.objects;

public final class MemberAccess {
    private static final class F {
        int i = 1;
        static String s = "static";

        void imethod() {
            System.out.println("Метод экземпляра");
        }

        static void smethod() {
            System.out.println("Статический метод");
        }
    }

    public static void main(String[] args) {
        F f = new F();
        System.out.println("Допустимы варианты 1, 2, 3, 4, 6, 8.");
        System.out.println("1. f.i = " + f.i);
        f.imethod();
        // f.s и f.smethod() компилируются, но статические члены принято вызывать через F.
        System.out.println("2 и 6. F.s = " + F.s);
        F.smethod();
        System.out.println("5 и 7. F.i и F.imethod() требуют экземпляра.");
    }
}
