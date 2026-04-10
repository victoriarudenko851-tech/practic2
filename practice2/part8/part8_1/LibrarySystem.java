package part8.part8_1;

import java.util.*;
import java.util.stream.*;

enum Genre {
    FICTION("Художественная литература"),
    SCIENCE("Наука"),
    HISTORY("История"),
    PROGRAMMING("Программирование"),
    ART("Искусство");

    private final String russianName;

    Genre(String russianName) {
        this.russianName = russianName;
    }

    public String getRussianName() { return russianName; }

    public static Genre fromString(String name) {
        for (Genre g : values()) {
            if (g.russianName.equalsIgnoreCase(name)) return g;
        }
        throw new IllegalArgumentException("Жанр не найден: " + name);
    }
}

record Book(String title, String author, int year, Genre genre, double price) {
    Book {
        if (title == null || title.isBlank())
            throw new IllegalArgumentException("Название книги не может быть пустым");
        if (author == null || author.isBlank())
            throw new IllegalArgumentException("Автор не может быть пустым");
        if (year < 1450 || year > java.time.Year.now().getValue())
            throw new IllegalArgumentException("Год издания вне допустимого диапазона");
        if (price < 0)
            throw new IllegalArgumentException("Цена не может быть отрицательной");
    }
}

sealed interface LibraryItem permits PhysicalBook, EBook {
    String getInfo();
    Book book();
}

record PhysicalBook(Book book, String shelf) implements LibraryItem {
    @Override
    public String getInfo() {
        return "[Печатная] «" + book.title() + "» — " + book.author()
                + " (" + book.year() + "), полка " + shelf
                + ", " + (int) book.price() + " руб.";
    }
}

record EBook(Book book, String format, double sizeMB) implements LibraryItem {
    @Override
    public String getInfo() {
        return "[Цифровая] «" + book.title() + "» — " + book.author()
                + " (" + book.year() + "), " + format
                + ", " + String.format("%.1f", sizeMB) + " МБ"
                + ", " + (int) book.price() + " руб.";
    }
}

interface Searchable {
    String getInfo();

    default boolean matches(String query) {
        return getInfo().toLowerCase().contains(query.toLowerCase());
    }

    static <T extends Searchable> List<T> search(List<T> items, String query) {
        return items.stream()
                .filter(item -> item.matches(query))
                .toList();
    }
}

class Library {
    private final List<LibraryItem> items = new ArrayList<>();

    public void add(LibraryItem item) {
        items.add(item);
    }

    public void printCatalog() {
        System.out.println("=== Каталог библиотеки ===");
        for (LibraryItem item : items) {
            String line = switch (item) {
                case PhysicalBook pb -> pb.getInfo();
                case EBook eb       -> eb.getInfo();
            };
            System.out.println(line);
        }
    }

    public Map<Genre, List<LibraryItem>> groupByGenre() {
        EnumMap<Genre, List<LibraryItem>> grouped = new EnumMap<>(Genre.class);
        for (Genre g : Genre.values()) grouped.put(g, new ArrayList<>());
        items.forEach(it -> grouped.get(it.book().genre()).add(it));
        return grouped;
    }

    public double totalValue() {
        return items.stream()
                .map(LibraryItem::book)
                .map(Book::price)
                .reduce(0.0, Double::sum);
    }

    public Optional<LibraryItem> mostExpensive() {
        return items.stream()
                .max(Comparator.comparingDouble(it -> it.book().price()));
    }

    public List<String> authorsByGenre(Genre genre) {
        return items.stream()
                .filter(it -> it.book().genre() == genre)
                .map(it -> it.book().author())
                .distinct()
                .sorted()
                .toList();
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library lib = new Library();

        lib.add(new PhysicalBook(
                new Book("Евгений Онегин", "Пушкин А.С.", 1833, Genre.FICTION, 450), "A-1"));
        lib.add(new PhysicalBook(
                new Book("Краткая история времени", "Хокинг С.", 1988, Genre.SCIENCE, 700), "B-2"));
        lib.add(new EBook(
                new Book("Effective Java", "Блох Дж.", 2018, Genre.PROGRAMMING, 1350), "PDF", 14.8));
        lib.add(new PhysicalBook(
                new Book("Преступление и наказание", "Достоевский Ф.М.", 1866, Genre.FICTION, 550), "A-3"));
        lib.add(new EBook(
                new Book("Чистый код", "Мартин Р.", 2008, Genre.PROGRAMMING, 1600), "EPUB", 9.1));
        lib.add(new PhysicalBook(
                new Book("Homo Deus", "Харари Ю.Н.", 2015, Genre.HISTORY, 850), "C-1"));
        lib.add(new EBook(
                new Book("Head First Java", "Сьерра К.", 2005, Genre.PROGRAMMING, 1200), "PDF", 18.3));
        lib.add(new PhysicalBook(
                new Book("Государь", "Макиавелли Н.", 1532, Genre.HISTORY, 380), "C-4"));
        lib.add(new EBook(
                new Book("Импрессионисты", "Бродская Н.", 2010, Genre.ART, 950), "PDF", 45.0));

        lib.printCatalog();

        System.out.println("\n=== Группировка по жанрам ===");
        lib.groupByGenre().forEach((genre, list) -> {
            if (!list.isEmpty()) {
                System.out.println(genre.getRussianName() + ": " + list.size() + " шт.");
            }
        });

        System.out.printf("%nОбщая стоимость коллекции: %.0f руб.%n", lib.totalValue());

        lib.mostExpensive().ifPresent(it ->
                System.out.println("Самая дорогая книга: " + it.getInfo()));

        System.out.println("\nАвторы (Программирование): "
                + lib.authorsByGenre(Genre.PROGRAMMING));
        System.out.println("Авторы (История): "
                + lib.authorsByGenre(Genre.HISTORY));
    }
}
