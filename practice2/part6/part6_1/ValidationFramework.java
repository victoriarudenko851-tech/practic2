package part6.part6_1;

import java.lang.annotation.*;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

// Часть A — заполненные пропуски аннотации @TestInfo
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface TestInfo {
    String author();
    String date();
    String description() default "";
    int priority() default 5;
}

// Часть B — валидационный фреймворк

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotEmpty {
    String message() default "Поле не может быть пустым";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Range {
    int min();
    int max();
    String message() default "Значение вне допустимого диапазона";
}

class RegistrationForm {
    @NotEmpty(message = "Имя обязательно")
    String name;

    @NotEmpty
    String email;

    @Range(min = 18, max = 120, message = "Возраст должен быть от 18 до 120")
    int age;

    RegistrationForm(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
}

class Validator {
    public static List<String> validate(Object obj) {
        List<String> errors = new ArrayList<>();
        Field[] fields = obj.getClass().getDeclaredFields();

        for (Field f : fields) {
            f.setAccessible(true);

            try {
                // Проверка @NotEmpty
                if (f.isAnnotationPresent(NotEmpty.class)) {
                    Object val = f.get(obj);
                    if (val == null || val.toString().isEmpty()) {
                        errors.add(f.getAnnotation(NotEmpty.class).message());
                    }
                }

                // Проверка @Range
                if (f.isAnnotationPresent(Range.class)) {
                    Range range = f.getAnnotation(Range.class);
                    int val = f.getInt(obj);
                    if (val < range.min() || val > range.max()) {
                        errors.add(range.message());
                    }
                }
            } catch (IllegalAccessException ex) {
                errors.add("Не удалось прочитать поле " + f.getName());
            }
        }

        return errors;
    }
}

public class ValidationFramework {
    public static void main(String[] args) {
        RegistrationForm valid = new RegistrationForm("Иван", "ivan@mail.ru", 25);
        RegistrationForm invalid = new RegistrationForm("", null, 15);

        System.out.println("=== Валидация корректной формы ===");
        List<String> err1 = Validator.validate(valid);
        System.out.println(err1.isEmpty() ? "Все поля валидны!" : err1);

        System.out.println("\n=== Валидация некорректной формы ===");
        List<String> err2 = Validator.validate(invalid);
        err2.forEach(msg -> System.out.println("  - " + msg));
    }
}
