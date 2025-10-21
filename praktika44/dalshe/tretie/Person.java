package praktika44.dalshe.tretie;

public class Person {
    private String fullName;
    private int age;

    // Конструктор без параметров
    public Person() {
        this.fullName = "Unknown";
        this.age = 0;
    }

    // Конструктор с параметрами
    public Person(String fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }

    // Метод move
    public void move() {
        System.out.println(fullName + " движется.");
    }

    // Метод talk
    public void talk() {
        System.out.println(fullName + " говорит.");
    }

    // Метод для получения информации о человеке (по желанию)
    @Override
    public String toString() {
        return "Person{" +
                "fullName='" + fullName + '\'' +
                ", age=" + age +
                '}';
    }
}

