package part7.part7_2;

import java.util.*;
import java.util.stream.*;

record Order(String customer, String product, double price, int quantity, String category) {
    double total() { return price * quantity; }
}

public class OrderAnalytics {
    public static void main(String[] args) {
        var orders = List.of(
            new Order("Анна", "Смартфон", 42000, 1, "Электроника"),
            new Order("Дмитрий", "Чехол", 800, 3, "Аксессуары"),
            new Order("Анна", "Ноутбук", 67000, 1, "Электроника"),
            new Order("Елена", "Учебник Java", 1500, 2, "Книги"),
            new Order("Фёдор", "Клавиатура", 4200, 1, "Аксессуары"),
            new Order("Дмитрий", "Колонка", 7500, 1, "Аксессуары"),
            new Order("Елена", "Монитор", 28000, 1, "Электроника"),
            new Order("Фёдор", "Провод HDMI", 600, 4, "Аксессуары"),
            new Order("Анна", "Учебник Python", 1100, 1, "Книги"),
            new Order("Дмитрий", "Мышь", 3200, 1, "Электроника"),
            new Order("Елена", "Подставка", 1800, 2, "Аксессуары")
        );

        // 1. Заказы с total > 5000
        System.out.println("=== Заказы дороже 5000 руб. ===");
        orders.stream()
              .filter(o -> o.total() > 5000)
              .forEach(System.out::println);

        // 2. Уникальные клиенты, отсортированные
        System.out.println("\n=== Клиенты (по алфавиту) ===");
        orders.stream()
              .map(Order::customer)
              .distinct()
              .sorted()
              .forEach(System.out::println);

        // 3. Общая выручка
        double revenue = orders.stream().mapToDouble(Order::total).sum();
        System.out.printf("%nОбщая выручка: %.0f руб.%n", revenue);

        // 4. Самый дорогой заказ
        orders.stream()
              .max(Comparator.comparingDouble(Order::total))
              .ifPresent(o -> System.out.println("\nСамый дорогой: " + o + " (" + o.total() + " руб.)"));

        // 5. Количество заказов по категориям
        System.out.println("\n=== По категориям ===");
        Map<String, Long> catCount = orders.stream()
                .collect(Collectors.groupingBy(Order::category, Collectors.counting()));
        catCount.forEach((cat, cnt) -> System.out.println(cat + ": " + cnt));

        // 6. Средняя стоимость заказа по клиенту
        System.out.println("\n=== Средняя стоимость по клиенту ===");
        Map<String, Double> avgPerCustomer = orders.stream()
                .collect(Collectors.groupingBy(Order::customer, Collectors.averagingDouble(Order::total)));
        avgPerCustomer.forEach((name, avg) -> System.out.printf("%s: %.2f руб.%n", name, avg));

        // 7. Разделение на дорогие/дешёвые
        Map<Boolean, List<Order>> split = orders.stream()
                .collect(Collectors.partitioningBy(o -> o.total() > 3000));
        System.out.println("\nДорогих (>3000): " + split.get(true).size());
        System.out.println("Дешёвых (<=3000): " + split.get(false).size());

        // 8. Уникальные товары дороже 1000, в верхнем регистре
        System.out.println("\n=== Товары дороже 1000 руб. ===");
        orders.stream()
              .filter(o -> o.price() > 1000)
              .map(Order::product)
              .distinct()
              .map(String::toUpperCase)
              .forEach(System.out::println);
    }
}
