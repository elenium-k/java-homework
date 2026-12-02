package lesson2;

public class Task8DiagonalArray {

    public static void main(String[] args) {
        int n = 5;
        int[][] array = new int[n][n];

        // заполняем обе диагонали единицами
        for (int i = 0; i < n; i++) {
            array[i][i] = 1;             // главная диагональ: [0][0], [1][1], ...
            array[i][n - 1 - i] = 1;     // побочная диагональ
        }

        // печать для проверки
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
