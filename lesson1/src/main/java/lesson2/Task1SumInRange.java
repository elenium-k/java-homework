package lesson2;

public class Task1SumInRange {

    public static void main(String[] args) {
        System.out.println(isSumInRange(5, 10));   // true  (15)
        System.out.println(isSumInRange(1, 5));    // false (6)
        System.out.println(isSumInRange(10, 10));  // true  (20, включительно)
        System.out.println(isSumInRange(15, 10));  // false (25)
    }

    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }


}
