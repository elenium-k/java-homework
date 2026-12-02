package lesson2;

public class Task6FillArray100 {

    public static void main(String[] args) {
        int[] array = new int[100];

        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1; // значения 1, 2, 3, ... 100
        }

        for (int element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
