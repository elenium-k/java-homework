package lesson7;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.StringJoiner;

/**
 * Сохранение AppData в csv-файл с разделителем ";".
 * Файл открывается без флага APPEND, поэтому старые данные
 * полностью перезаписываются.
 */
public class CsvSaver {

    public static final String DELIMITER = ";";

    public static void save(AppData appData, String fileName) throws IOException {
        Path path = Paths.get(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write(joinRow(appData.getHeader()));
            writer.newLine();

            for (int[] row : appData.getData()) {
                writer.write(joinInts(row));
                writer.newLine();
            }
        }
    }

    private static String joinRow(String[] row) {
        StringJoiner joiner = new StringJoiner(DELIMITER);
        for (String cell : row) {
            joiner.add(cell);
        }
        return joiner.toString();
    }

    private static String joinInts(int[] row) {
        StringJoiner joiner = new StringJoiner(DELIMITER);
        for (int value : row) {
            joiner.add(String.valueOf(value));
        }
        return joiner.toString();
    }
}
