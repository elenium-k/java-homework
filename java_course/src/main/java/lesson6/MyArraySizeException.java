package lesson6;

/**
 * Бросается, если на вход методу пришёл массив не 4х4.
 */
public class MyArraySizeException extends RuntimeException {

    private final int rows;
    private final int cols;

    public MyArraySizeException(int rows, int cols) {
        super("Неверный размер массива: " + rows + "x" + cols + ", а требуется 4x4");
        this.rows = rows;
        this.cols = cols;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }
}
