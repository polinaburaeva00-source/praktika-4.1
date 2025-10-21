package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe;

public class Schoolboy extends Learner {
    private String schoolName;

    public Schoolboy(String name, int age, String schoolName) {
        super(name, age);
        this.schoolName = schoolName;
    }

    public String getSchoolName() {
        return schoolName;
    }
}

