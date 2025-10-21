package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe;

public class EmployeeTest {
    public static void main(String[] args) {
        Employer[] employees = new Employer[3];

        // Создаем объекты
        employees[0] = new Employer("Иван", "Иванов", 50000);
        employees[1] = new Manager("Петр", "Петров", 60000, 15000);
        employees[2] = new Manager("Сидор", "Сидоров", 55000, 10000);

        // Отображаем доход для каждого работника
        for (Employer employee : employees) {
            System.out.println(employee.firstName + " " + employee.lastName +
                    " имеет доход: " + employee.getIncome(20)); // Пример 20 отработанных дней
        }
    }
}

