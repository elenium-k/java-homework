package lesson2;

public class Task7MultiplyLessThanSix {

    public static void main(String[] args) {
        int[] array = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};

        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] *= 2;
            }
        }

        for (int element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
        // Результат: 2 10 6 4 11 8 10 4 8 8 9 2
    }
}
