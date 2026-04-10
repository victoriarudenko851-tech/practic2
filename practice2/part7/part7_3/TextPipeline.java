package part7.part7_3;

import java.util.*;
import java.util.function.Function;

public class TextPipeline {
    public static void main(String[] args) {
        // === Часть A: Композиция функций ===

        Function<String, String> trim = String::trim;
        Function<String, String> lower = String::toLowerCase;
        Function<String, String> removeExtraSpaces = s -> s.replaceAll("\\s+", " ");
        Function<String, String> capitalize = s -> {
            if (s.isEmpty()) return s;
            return Character.toUpperCase(s.charAt(0)) + s.substring(1);
        };

        // Собираем конвейер через andThen
        Function<String, String> normalize =
                trim.andThen(lower).andThen(removeExtraSpaces).andThen(capitalize);

        String[] inputs = {
            "   ПРИВЕТ    МИР   ",
            "  jAVA    ProGRAMMING    is    FUN  ",
            "   hello   world   hello   java   hello  "
        };

        System.out.println("=== Нормализация строк ===");
        for (String raw : inputs) {
            System.out.println("\"" + raw + "\" -> \"" + normalize.apply(raw) + "\"");
        }

        // === Часть B: Локальный класс ===

        class WordCounter {
            private final String text;

            WordCounter(String text) {
                this.text = text;
            }

            Map<String, Integer> count() {
                Map<String, Integer> freqMap = new LinkedHashMap<>();
                String[] tokens = text.toLowerCase().split("\\s+");
                for (String token : tokens) {
                    freqMap.put(token, freqMap.getOrDefault(token, 0) + 1);
                }
                return freqMap;
            }

            String mostFrequent() {
                Map<String, Integer> freq = count();
                String best = "";
                int maxCount = 0;
                for (var entry : freq.entrySet()) {
                    if (entry.getValue() > maxCount) {
                        maxCount = entry.getValue();
                        best = entry.getKey();
                    }
                }
                return best;
            }
        }

        System.out.println("\n=== Частотный анализ ===");
        String normalized = normalize.apply("   hello   world   hello   java   hello  ");
        WordCounter counter = new WordCounter(normalized);
        System.out.println("Текст: \"" + normalized + "\"");
        System.out.println("Частоты: " + counter.count());
        System.out.println("Самое частое: " + counter.mostFrequent());
    }
}
