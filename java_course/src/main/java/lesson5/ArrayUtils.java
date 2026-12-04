package lesson5;

/**
 * Задание 1: метод, меняющий два элемента массива местами.
 * Массив может быть любого ссылочного типа — за счёт дженерика <E>.
 */
public class ArrayUtils {

    public static <E> void swap(E[] array, int i, int j) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }
        if (i < 0 || i >= array.length || j < 0 || j >= array.length) {
            throw new IndexOutOfBoundsException(
                    "Индексы вне границ массива: i=" + i + ", j=" + j + ", длина=" + array.length);
        }
        E tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }
}
