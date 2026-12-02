package lesson2;

public class Task5ReplaceBinaryArray {

    public static void main(String[] args) {
        int[] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};

        for (int i = 0; i < array.length; i++) {
            array[i] = (array[i] == 0) ? 1 : 0;
        }

        for (int element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
        // Результат: 0 0 1 1 0 1 0 0 1 1
    }
}
