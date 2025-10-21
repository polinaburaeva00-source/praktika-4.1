package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe;

public class Employer {
    protected String firstName;
    protected String lastName;
    protected double income; // Зарплата

    public Employer(String firstName, String lastName, double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.income = income;
    }

    // Метод для получения дохода
    public double getIncome(int workedDays) {
        return income * workedDays / 30 * 12; // Предполагая, что в месяце 30 дней
    }
}

