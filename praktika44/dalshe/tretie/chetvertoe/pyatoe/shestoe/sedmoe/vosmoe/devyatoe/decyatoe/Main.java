package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe.vosmoe.devyatoe.decyatoe;

public class Main {
    public static void main(String[] args) {
        Transport car = new Car(100, 0.5);
        Transport airplane = new Airplane(600, 2);
        Transport train = new Train(80, 0.3);
        Transport ship = new Ship(30, 1);

        double distance = 1000; // расстояние в км
        double weight = 2000; // вес в кг

        System.out.printf("Автомобиль: Время: %.2f ч, Стоимость: %.2f%n",
                car.calculateTime(distance),
                car.calculateCost(distance, weight));
        System.out.printf("Самолет: Время: %.2f ч, Стоимость: %.2f%n",
                airplane.calculateTime(distance),
                airplane.calculateCost(distance, weight));
        System.out.printf("Поезд: Время: %.2f ч, Стоимость: %.2f%n",
                train.calculateTime(distance),
                train.calculateCost(distance, weight));
        System.out.printf("Корабль: Время: %.2f ч, Стоимость: %.2f%n",
                ship.calculateTime(distance),
                ship.calculateCost(distance, weight));
    }
}

