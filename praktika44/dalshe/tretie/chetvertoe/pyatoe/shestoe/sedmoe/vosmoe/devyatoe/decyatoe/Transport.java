package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe.vosmoe.devyatoe.decyatoe;

abstract class Transport {
    protected double speed; // Скорость в км/ч
    protected double costPerKm; // Стоимость за км

    public Transport(double speed, double costPerKm) {
        this.speed = speed;
        this.costPerKm = costPerKm;
    }

    public abstract double calculateTime(double distance);

    public abstract double calculateCost(double distance, double weight);
}

