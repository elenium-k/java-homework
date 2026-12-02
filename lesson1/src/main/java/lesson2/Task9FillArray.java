package lesson2;

import java.util.Arrays;

public class Task9FillArray {

    public static int[] fillArray(int len, int initialValue) {
        int[] array = new int[len];
        for (int i = 0; i < len; i++) {
            array[i] = initialValue;
        }
        return array;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(fillArray(5, 7)));   // [7, 7, 7, 7, 7]
        System.out.println(Arrays.toString(fillArray(3, 0)));   // [0, 0, 0]
        System.out.println(Arrays.toString(fillArray(0, 42)));  // []
    }
}
