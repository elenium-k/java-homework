package lesson2;

public class Task4aLeapYear {

    public static boolean isLeapYear(int year) {
        // каждый 4-й год - високосный, кроме каждого 100-го,
        // при этом каждый 400-й - високосный
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void main(String[] args) {
        System.out.println(isLeapYear(2024)); // true
        System.out.println(isLeapYear(2023)); // false
        System.out.println(isLeapYear(1900)); // false (делится на 100, но не на 400)
        System.out.println(isLeapYear(2000)); // true  (делится на 400)
    }
}
