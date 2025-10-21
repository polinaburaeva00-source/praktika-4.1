package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe;

public class LearnerTest {
    public static void main(String[] args) {
        Learner[] learners = new Learner[5];

        // Заполнение массива объектами
        learners[0] = new Schoolboy("Алексей", 15, "Гимназия №1");
        learners[1] = new Student("Мария", 20, "Университет ИТ");
        learners[2] = new Schoolboy("Кatherine", 14, "Школа №5");
        learners[3] = new Student("Дмитрий", 22, "Политехнический университет");
        learners[4] = new Schoolboy("Игорь", 16, "Лицей №2");

        // Вывод информации о школьниках
        System.out.println("Школьники:");
        for (Learner learner : learners) {
            if (learner instanceof Schoolboy) {
                Schoolboy schoolboy = (Schoolboy) learner;
                System.out.println("Имя: " + schoolboy.getName() + ", Возраст: " + schoolboy.getAge() +
                        ", Школа: " + schoolboy.getSchoolName());
            }
        }

        // Вывод информации о студентах
        System.out.println("\nСтуденты:");
        for (Learner learner : learners) {
            if (learner instanceof Student) {
                Student student = (Student) learner;
                System.out.println("Имя: " + student.getName() + ", Возраст: " + student.getAge() +
                        ", Университет: " + student.getUniversityName());
            }
        }
    }
}

