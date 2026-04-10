package part2.part2_3;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

interface Loggable {
    String getComponentName();

    default void log(String message) {
        String ts = formatTimestamp();
        System.out.println("[" + ts + "] [" + getComponentName() + "] " + message);
    }

    default void logError(String message) {
        String ts = formatTimestamp();
        System.out.println("[" + ts + "] [" + getComponentName() + "] ОШИБКА: " + message);
    }

    private String formatTimestamp() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");
        return LocalTime.now().format(fmt);
    }

    static String getLogLevel() {
        return "INFO";
    }
}

class DatabaseService implements Loggable {
    @Override
    public String getComponentName() {
        return "DatabaseService";
    }

    public void connect(String url) {
        log("Подключение к " + url);
        log("Подключение установлено");
    }
}

class AuthService implements Loggable {
    @Override
    public String getComponentName() {
        return "AuthService";
    }

    public void login(String username, boolean success) {
        if (success) {
            log("Вход пользователя: " + username + " — успешно");
        } else {
            logError("Вход пользователя: " + username + " — отказано");
        }
    }
}

public class LoggableDemo {
    public static void main(String[] args) {
        DatabaseService db = new DatabaseService();
        AuthService auth = new AuthService();

        System.out.println("Уровень логирования: " + Loggable.getLogLevel());
        System.out.println();

        db.connect("jdbc:postgresql://localhost/mydb");
        System.out.println();

        auth.login("admin", true);
        auth.login("hacker", false);
    }
}
