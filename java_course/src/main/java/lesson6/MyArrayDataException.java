package lesson6;

/**
 * Бросается, если в ячейке массива лежит не число.
 * Хранит координаты ячейки и само значение.
 */
public class MyArrayDataException extends RuntimeException {

    private final int row;
    private final int col;
    private final String value;

    public MyArrayDataException(int row, int col, String value, Throwable cause) {
        super("В ячейке [" + row + "][" + col + "] лежит не число: \"" + value + "\"", cause);
        this.row = row;
        this.col = col;
        this.value = value;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String getValue() {
        return value;
    }
}
