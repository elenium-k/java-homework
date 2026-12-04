package lesson6;

public class Main {

    public static void main(String[] args) {
        // 1. Корректный массив 4х4 — сумма считается
        String[][] goodArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };
        processArray(goodArray);

        // 2. Массив неправильного размера — MyArraySizeException
        String[][] wrongSizeArray = {
                {"1", "2", "3"},
                {"4", "5", "6"},
                {"7", "8", "9"}
        };
        processArray(wrongSizeArray);

        // 3. В одной из ячеек текст — MyArrayDataException
        String[][] badDataArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "X", "11", "12"},
                {"13", "14", "15", "16"}
        };
        processArray(badDataArray);
    }

    private static void processArray(String[][] array) {
        try {
            System.out.println("Сумма элементов массива: " + ArraySumProcessor.sum(array));
        } catch (MyArraySizeException e) {
            System.out.println("Ошибка размера: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Ошибка данных: " + e.getMessage()
                    + " (строка " + e.getRow() + ", столбец " + e.getCol() + ")");
        }
    }
}
