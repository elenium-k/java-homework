package lesson2;

public class Task4PrintStringTimes {

    public static void printStringTimes(String text, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(text);
        }
    }

    public static void main(String[] args) {
        printStringTimes("Hello, world!", 3);
        printStringTimes("Java", 0); // ничего не напечатает
    }
}
