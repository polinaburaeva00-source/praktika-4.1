package praktika44.dalshe;

public class Phone {
    private String number;
    private String model;
    private double weight;

    // Конструктор с тремя параметрами
    public Phone(String number, String model, double weight) {
        this.number = number;
        this.model = model;
        this.weight = weight;
    }

    // Конструктор с двумя параметрами
    public Phone(String number, String model) {
        this(number, model, 0.0); // Вызов конструктора с тремя параметрами
    }

    // Конструктор без параметров
    public Phone() {
        this.number = "Unknown";
        this.model = "Unknown";
        this.weight = 0.0;
    }

    // Метод для получения номера телефона
    public String getNumber() {
        return this.number;
    }

    // Метод для получения вызова
    public void receiveCall(String name) {
        System.out.println("Звонит " + name);
    }

    // Перегрузка метода receiveCall
    public void receiveCall(String name, String callerNumber) {
        System.out.println("Звонит " + name + " с номера " + callerNumber);
    }

    // Метод для отправки сообщений
    public void sendMessage(String... numbers) {
        System.out.println("Отправка сообщения на номера:");
        for (String num : numbers) {
            System.out.println(num);
        }
    }

    @Override
    public String toString() {
        return "Phone{" +
                "number='" + number + '\'' +
                ", model='" + model + '\'' +
                ", weight=" + weight +
                '}';
    }
}
