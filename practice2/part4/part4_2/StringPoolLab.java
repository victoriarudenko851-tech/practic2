package part4.part4_2;

public class StringPoolLab {
    public static void main(String[] args) {
        // Создание строк разными способами
        String s1 = "Hello";                       // литерал — попадает в Pool
        String s2 = "Hello";                       // тот же литерал — ссылка из Pool
        String s3 = new String("Hello");           // новый объект в куче
        String s4 = new String("Hello");           // ещё один новый объект в куче
        String s5 = s3.intern();                   // intern() возвращает ссылку из Pool
        String s6 = "Hel" + "lo";                  // компилятор склеивает литералы → Pool
        String half = "Hel";
        String s7 = half + "lo";                   // конкатенация с переменной → новый объект

        // Прогноз: true — оба указывают на один объект в Pool
        System.out.println("s1 == s2      : " + (s1 == s2) + " | equals: " + s1.equals(s2));

        // Прогноз: false — s3 создан через new, это другой объект
        System.out.println("s1 == s3      : " + (s1 == s3) + " | equals: " + s1.equals(s3));

        // Прогноз: false — два разных объекта через new
        System.out.println("s3 == s4      : " + (s3 == s4) + " | equals: " + s3.equals(s4));

        // Прогноз: true — intern() вернул ссылку из Pool, совпадает с s1
        System.out.println("s1 == s5      : " + (s1 == s5) + " | equals: " + s1.equals(s5));

        // Прогноз: true — "Hel" + "lo" вычислено компилятором, это тот же литерал
        System.out.println("s1 == s6      : " + (s1 == s6) + " | equals: " + s1.equals(s6));

        // Прогноз: false — конкатенация с переменной создаёт новый объект в runtime
        System.out.println("s1 == s7      : " + (s1 == s7) + " | equals: " + s1.equals(s7));

        // StringBuilder — собираем "Hello" по буквам
        StringBuilder builder = new StringBuilder();
        builder.append('H');
        builder.append('e');
        builder.append('l');
        builder.append('l');
        builder.append('o');
        String s8 = builder.toString();

        // Прогноз: false — toString() всегда создаёт новый объект
        System.out.println("s1 == sb      : " + (s1 == s8) + " | equals: " + s1.equals(s8));
    }
}
