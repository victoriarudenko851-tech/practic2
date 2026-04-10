package part5.part5_1;

import java.util.*;

enum Grade {
    A("Отлично", 4.0),
    B("Хорошо", 3.0),
    C("Удовлетворительно", 2.0),
    D("Неудовлетворительно", 1.0),
    F("Провал", 0.0);

    private final String description;
    private final double gpaValue;

    Grade(String description, double gpaValue) {
        this.description = description;
        this.gpaValue = gpaValue;
    }

    public String getDescription() { return description; }
    public double getGpaValue() { return gpaValue; }

    public boolean isPassing() {
        return this != F && this != D;
    }

    public static Grade fromScore(int score) {
        if (score >= 90) return A;
        else if (score >= 80) return B;
        else if (score >= 70) return C;
        else if (score >= 60) return D;
        else return F;
    }
}

record Student(String name, int id) {
    Student {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Имя не должно быть пустым");
        if (id <= 0)
            throw new IllegalArgumentException("ID должен быть > 0");
    }
}

public class GradeSystem {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Анна", 1),
            new Student("Виктор", 2),
            new Student("Елена", 3),
            new Student("Дмитрий", 4),
            new Student("Кира", 5),
            new Student("Олег", 6),
            new Student("Софья", 7)
        };
        int[] scores = {92, 84, 71, 63, 48, 90, 77};

        // Присваиваем оценки
        Grade[] assigned = new Grade[students.length];
        for (int i = 0; i < students.length; i++) {
            assigned[i] = Grade.fromScore(scores[i]);
        }

        // Группировка через EnumMap
        EnumMap<Grade, List<Student>> map = new EnumMap<>(Grade.class);
        for (Grade g : Grade.values()) {
            map.put(g, new ArrayList<>());
        }
        for (int i = 0; i < students.length; i++) {
            map.get(assigned[i]).add(students[i]);
        }

        // Проходные оценки через EnumSet
        EnumSet<Grade> passingGrades = EnumSet.noneOf(Grade.class);
        for (Grade g : Grade.values()) {
            if (g.isPassing()) passingGrades.add(g);
        }
        System.out.println("Проходные оценки: " + passingGrades);
        System.out.println();

        // Сводка
        System.out.println("=== Сводка по оценкам ===");
        for (Map.Entry<Grade, List<Student>> entry : map.entrySet()) {
            Grade g = entry.getKey();
            List<Student> list = entry.getValue();
            System.out.printf("%s (%s, GPA=%.1f): %d чел.%n",
                    g, g.getDescription(), g.getGpaValue(), list.size());
            for (Student s : list) {
                System.out.println("  - " + s.name());
            }
        }

        // Средний GPA
        double gpaSum = 0;
        for (Grade g : assigned) {
            gpaSum += g.getGpaValue();
        }
        System.out.printf("%nСредний GPA: %.2f%n", gpaSum / assigned.length);
    }
}
