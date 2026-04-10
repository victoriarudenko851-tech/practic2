package part1.part1_3;

import java.util.ArrayList;
import java.util.Arrays;

public class VarDemo {
    // var field = 10; // Ошибка: var запрещён для полей класса

    public static void main(String[] args) {
        // Пример 1: целое число
        var age = 42;
        System.out.println(age + " -> " + ((Object) age).getClass().getSimpleName());

        // Пример 2: строка
        var greeting = "Java";
        System.out.println(greeting + " -> " + greeting.getClass().getSimpleName());

        // Пример 3: коллекция
        var words = new ArrayList<String>();
        words.add("один");
        words.add("два");
        System.out.println(words + " -> " + words.getClass().getSimpleName());

        // Пример 4: массив
        var nums = new int[]{1, 2, 3};
        System.out.println(Arrays.toString(nums) + " -> " + nums.getClass().getSimpleName());

        // Пример 5: пользовательский объект
        var myObj = new Object() {
            String label = "BankAccount";
        };
        System.out.println(myObj.label + " -> пользовательский объект");

        /*
         * Случаи, когда var НЕ компилируется:
         *
         * 1) var x;
         *    — нет инициализации, компилятор не может вывести тип
         *
         * 2) public static void foo(var param) {}
         *    — var нельзя использовать в параметрах методов
         *
         * 3) var field = 10; (на уровне класса)
         *    — var запрещён для полей класса
         *
         * 4) var nothing = null;
         *    — null не имеет типа, компилятор не может определить тип переменной
         */
    }
}
