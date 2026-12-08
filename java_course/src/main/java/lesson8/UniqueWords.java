package lesson8;

import java.util.*;
import java.util.stream.Collectors;

public class UniqueWords {
    public static void main(String[] args) {
        String[] words = {
                "кот", "собака", "кот", "пёс", "мышь",
                "кот", "хомяк", "мышь", "попугай", "собака",
                "лошадь", "хомяк", "корова", "кот", "лошадь"
        };

        // Список уникальных слов (дубликаты отброшены), порядок сохраняем
        List<String> uniqueWords = Arrays.stream(words)
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Уникальные слова: " + uniqueWords);

        // Сколько раз встречается каждое слово
        Map<String, Integer> counts = new HashMap<>();
        for (String word : words) {
            counts.merge(word, 1, Integer::sum);
        }

        System.out.println("Количество повторов:");
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            System.out.printf("\"%s\" — %d раз(а)%n", entry.getKey(), entry.getValue());
        }
    }
}