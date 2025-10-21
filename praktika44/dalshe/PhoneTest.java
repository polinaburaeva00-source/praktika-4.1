package praktika44.dalshe;

// PhoneTest.java
public class PhoneTest {
    public static void main(String[] args) {
        // Создание трех экземпляров класса Phone
        Phone phone1 = new Phone("123-456-789", "Model A", 150.0);
        Phone phone2 = new Phone("987-654-321", "Model B");
        Phone phone3 = new Phone(); // Конструктор без параметров

        // Вывод значений переменных
        System.out.println(phone1);
        System.out.println(phone2);
        System.out.println(phone3);

        // Вызов методов
        phone1.receiveCall("Alice");
        phone2.receiveCall("Bob", "111-222-333");

        // Получение номеров телефонов
        System.out.println("Номер телефона первого телефона: " + phone1.getNumber());
        System.out.println("Номер телефона второго телефона: " + phone2.getNumber());

        // Отправка сообщения
        phone1.sendMessage("555-555-555", "666-666-666", "777-777-777");
    }
}
