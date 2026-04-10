package part7.part7_1;

import java.util.*;
import java.util.function.*;

public class RefactorStep1 {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>(Arrays.asList("Москва", "Берлин", "Токио", "Нью-Йорк", "Париж"));

        // 1. Лямбда вместо анонимного Comparator
        cities.sort((a, b) -> Integer.compare(a.length(), b.length()));

        // 2. Лямбда вместо анонимного Consumer
        cities.forEach(city -> System.out.println(city));

        // 3. Лямбда вместо анонимного Function
        Function<String, String> toUpper = s -> s.toUpperCase();

        // 4. Лямбда вместо анонимного Predicate
        Predicate<String> isLong = s -> s.length() > 5;

        // 5. Лямбда вместо анонимного Function
        Function<String, String> exclaim = s -> s + "!";

        // 6. Лямбда вместо анонимного Supplier
        Supplier<List<String>> listFactory = () -> new ArrayList<>();

        List<String> result = listFactory.get();
        for (String city : cities) {
            if (isLong.test(city)) {
                result.add(toUpper.apply(city));
            }
        }
        System.out.println("Длинные города: " + result);
    }
}
