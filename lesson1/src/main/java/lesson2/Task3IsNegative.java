package lesson2;

public class Task3IsNegative {

    public static boolean isNegative(int number) {
        // ноль считаем положительным числом, поэтому отрицательное - только < 0
        return number < 0;
    }

    public static void main(String[] args) {
        System.out.println(isNegative(-5)); // true
        System.out.println(isNegative(0));  // false (ноль - положительное)
        System.out.println(isNegative(42)); // false
    }
}
