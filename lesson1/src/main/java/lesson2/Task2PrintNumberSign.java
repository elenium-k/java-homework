package lesson2;

public class Task2PrintNumberSign {

    public static void printNumberSign(int number) {
        // ноль считаем положительным числом
        if (number >= 0) {
            System.out.println(number + " - положительное число");
        } else {
            System.out.println(number + " - отрицательное число");
        }
    }

    public static void main(String[] args) {
        printNumberSign(7);
        printNumberSign(0);   // ноль -> положительное
        printNumberSign(-3);
    }
}
