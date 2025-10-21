package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe.vosmoe.devyatoe;

public abstract class Furniture {
    protected String material; // Материал
    protected String color;     // Цвет

    public Furniture(String material, String color) {
        this.material = material;
        this.color = color;
    }

    public abstract double getPrice(); // Абстрактный метод получения цены

    @Override
    public String toString() {
        return "Furniture{" +
                "material='" + material + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}

