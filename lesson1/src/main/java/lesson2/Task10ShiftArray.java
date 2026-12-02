package lesson2;

import java.util.Arrays;

public class Task10ShiftArray {

    // Сдвиг элементов массива на n позиций циклично, без вспомогательных массивов.
    // n > 0 - сдвиг вправо, n < 0 - сдвиг влево.
    public static void shift(int[] array, int n) {
        if (array == null || array.length <= 1) {
            return;
        }
        int len = array.length;
        // нормализуем: сдвиг на len позиций возвращает массив в исходное состояние
        int shift = n % len;
        if (shift < 0) {
            shift += len;
        }

        // сдвиг вправо на shift == сдвиг влево на (len - shift)
        reverse(array, 0, len - shift - 1); // левая часть
        reverse(array, len - shift, len - 1); // правая часть
        reverse(array, 0, len - 1);          // весь массив
    }

    // разворот части массива от begin до end включительно
    private static void reverse(int[] array, int begin, int end) {
        while (begin < end) {
            int temp = array[begin];
            array[begin] = array[end];
            array[end] = temp;
            begin++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        shift(a, 1); // на один вправо
        System.out.println(Arrays.toString(a)); // [3, 1, 2]

        int[] b = {3, 5, 6, 1};
        shift(b, -2); // на два влево
        System.out.println(Arrays.toString(b)); // [6, 1, 3, 5]

        int[] c = {1, 2, 3, 4, 5};
        shift(c, 7); // сдвиг больше длины массива: 7 % 5 = 2 вправо
        System.out.println(Arrays.toString(c)); // [4, 5, 1, 2, 3]
    }
}
