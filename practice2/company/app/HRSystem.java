package company.app;

import company.core.Employee;

public class HRSystem {
    public static void main(String[] args) {
        Employee emp = new Employee("Иван", 30, 80000, "secret");

        // Строка A: компилируется — name объявлено как public
        System.out.println(emp.name);

        // Строка B: НЕ компилируется — age protected, а HRSystem в другом пакете и не наследует Employee
        // System.out.println(emp.age);

        // Строка C: НЕ компилируется — salary package-private, разные пакеты
        // System.out.println(emp.salary);

        // Строка D: НЕ компилируется — password private
        // System.out.println(emp.password);

        // Строка E: компилируется — getRole() public
        System.out.println(emp.getRole());

        // Строка F: НЕ компилируется — promote() protected, нет наследования из другого пакета
        // emp.promote(5000);

        // Строка G: НЕ компилируется — printSummary() package-private, другой пакет
        // emp.printSummary();

        // Строка H: НЕ компилируется — validatePassword() private
        // emp.validatePassword("secret");
    }
}
