package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe;

public class Manager extends Employer {
    private double averageSum; // Средняя сумма дополнительных выплат

    public Manager(String firstName, String lastName, double income, double averageSum) {
        super(firstName, lastName, income);
        this.averageSum = averageSum;
    }

    // Переопределение метода получения дохода
    @Override
    public double getIncome(int workedDays) {
        double baseIncome = super.getIncome(workedDays);
        return baseIncome + averageSum; // Добавляем доход от продаж
    }
}

