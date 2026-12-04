package lesson7;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        String fileName = "app_data.csv";

        // Готовим данные и сохраняем в csv
        AppData appData = new AppData(
                new String[]{"Value 1", "Value 2", "Value 3"},
                new int[][]{
                        {100, 200, 123},
                        {300, 400, 500}
                });
        CsvSaver.save(appData, fileName);
        System.out.println("Данные сохранены в " + fileName);

        // Если сохранить ещё раз — старое содержимое файла полностью перезаписывается
        AppData newData = new AppData(
                new String[]{"A", "B", "C"},
                new int[][]{
                        {1, 2, 3},
                        {4, 5, 6},
                        {7, 8, 9}
                });
        CsvSaver.save(newData, fileName);

        // Загружаем файл целиком обратно
        AppData loaded = CsvLoader.load(fileName);
        System.out.println("\nЗаголовок: " + String.join(" | ", loaded.getHeader()));
        System.out.println("Данные:");
        for (int[] row : loaded.getData()) {
            System.out.println("  " + java.util.Arrays.toString(row));
        }
    }
}
