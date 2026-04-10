package part7.part7_1;

import java.util.*;
import java.util.function.*;

public class RefactorStep2 {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>(Arrays.asList("Москва", "Берлин", "Токио", "Нью-Йорк", "Париж"));

        // 1. Comparator.comparingInt + ссылка на метод String::length
        cities.sort(Comparator.comparingInt(String::length));

        // 2. Ссылка на метод System.out::println
        cities.forEach(System.out::println);

        // 3. Ссылка на метод String::toUpperCase
        Function<String, String> toUpper = String::toUpperCase;

        // 4. Нельзя заменить на ссылку — составная операция (length + сравнение)
        Predicate<String> isLong = s -> s.length() > 5;

        // 5. Нельзя заменить — конкатенация с литералом, нет подходящего метода
        Function<String, String> exclaim = s -> s + "!";

        // 6. Ссылка на конструктор ArrayList::new
        Supplier<List<String>> listFactory = ArrayList::new;

        /*
         * Этап 3 — объяснение:
         *
         * isLong (пункт 4): нельзя заменить, потому что это составная логика —
         * вызов s.length() и сравнение результата с числом 5.
         * Ссылка на метод может указывать только на один конкретный метод.
         *
         * exclaim (пункт 5): нельзя заменить, потому что это конкатенация
         * строки с литералом "!". Нет готового метода, который принимает строку
         * и возвращает строку с "!" на конце.
         */

        List<String> result = listFactory.get();
        for (String city : cities) {
            if (isLong.test(city)) {
                result.add(toUpper.apply(city));
            }
        }
        System.out.println("Длинные города: " + result);
    }
}
