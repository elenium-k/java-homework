package lesson7;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * Загрузка csv-файла целиком: сначала читаем все строки,
 * затем первую считаем заголовком, остальные разбираем в int[][].
 * Разделитель столбцов — ";".
 */
public class CsvLoader {

    public static final String DELIMITER = ";";

    public static AppData load(String fileName) throws IOException {
        // Файл читается целиком за один вызов
        List<String> lines = Files.readAllLines(Paths.get(fileName), StandardCharsets.UTF_8);

        if (lines.isEmpty()) {
            throw new IOException("Файл пуст: " + fileName);
        }

        String[] header = lines.get(0).split(DELIMITER);

        int[][] data = new int[lines.size() - 1][];
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) {
                // пустые строки в конце файла пропускаем
                data[i - 1] = new int[0];
                continue;
            }
            String[] cells = line.split(DELIMITER);
            data[i - 1] = new int[cells.length];
            for (int j = 0; j < cells.length; j++) {
                data[i - 1][j] = Integer.parseInt(cells[j].trim());
            }
        }

        return new AppData(header, data);
    }
}
