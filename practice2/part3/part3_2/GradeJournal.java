package part3.part3_2;

public class GradeJournal {

    public static double average(int[] grades) {
        int total = 0;
        for (int g : grades) {
            total += g;
        }
        return (double) total / grades.length;
    }

    public static int max(int[] grades) {
        int result = grades[0];
        for (int i = 1; i < grades.length; i++) {
            if (grades[i] > result) result = grades[i];
        }
        return result;
    }

    public static int min(int[] grades) {
        int result = grades[0];
        for (int i = 1; i < grades.length; i++) {
            if (grades[i] < result) result = grades[i];
        }
        return result;
    }

    public static void main(String[] args) {
        String[] names = {"Алиса", "Борис", "Вера", "Глеб"};
        int[][] grades = {
            {5, 4, 5, 5, 3},
            {3, 3, 4},
            {5, 5, 5, 5, 5, 4},
            {4, 3, 4, 5}
        };

        System.out.println("=== Журнал оценок ===");

        String bestStudent = "";
        double highestAvg = 0;

        for (int i = 0; i < names.length; i++) {
            double avg = average(grades[i]);
            int lo = min(grades[i]);
            int hi = max(grades[i]);
            System.out.printf("%-7s | Оценок: %d | Средний: %.2f | Мин: %d | Макс: %d%n",
                    names[i], grades[i].length, avg, lo, hi);
            if (avg > highestAvg) {
                highestAvg = avg;
                bestStudent = names[i];
            }
        }

        System.out.printf("%nЛучший студент: %s (средний балл: %.2f)%n", bestStudent, highestAvg);
    }
}
