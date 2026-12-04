package lesson6;

/**
 * Метод принимает двумерный строковый массив строго 4х4,
 * преобразует каждый элемент в int и возвращает сумму.
 */
public class ArraySumProcessor {

    public static final int REQUIRED_SIZE = 4;

    public static int sum(String[][] array) {
        checkSize(array);

        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                try {
                    sum += Integer.parseInt(array[i][j].trim());
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(i, j, array[i][j], e);
                }
            }
        }
        return sum;
    }

    private static void checkSize(String[][] array) {
        if (array == null || array.length != REQUIRED_SIZE) {
            throw new MyArraySizeException(array == null ? 0 : array.length, REQUIRED_SIZE);
        }
        for (String[] row : array) {
            if (row == null || row.length != REQUIRED_SIZE) {
                throw new MyArraySizeException(row == null ? 0 : row.length, REQUIRED_SIZE);
            }
        }
    }
}
