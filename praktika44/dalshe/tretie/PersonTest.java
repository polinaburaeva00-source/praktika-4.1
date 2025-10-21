package praktika44.dalshe.tretie;

public class PersonTest {
    public static void main(String[] args) {
        // Создание первого объекта с помощью конструктора по умолчанию
        Person person1 = new Person();

        // Создание второго объекта с помощью конструктора с параметрами
        Person person2 = new Person("Alice", 30);

        // Вызов методов для первого объекта
        person1.move();
        person1.talk();

        // Вызов методов для второго объекта
        person2.move();
        person2.talk();

        // Дополнительно, вы можете вывести информацию о каждом объекте, если хотите
        System.out.println(person1);
        System.out.println(person2);
    }
}

