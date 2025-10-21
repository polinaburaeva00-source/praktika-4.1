package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe;

public class Student extends Learner {
    private String universityName;

    public Student(String name, int age, String universityName) {
        super(name, age);
        this.universityName = universityName;
    }

    public String getUniversityName() {
        return universityName;
    }
}

