package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe.vosmoe;

public class Square extends Rectangle {
    public Square(String color, boolean filled, double side) {
        super(color, filled, side, side); // Передаем сторону как ширину и высоту
    }

    @Override
    public String toString() {
        return "Square{" +
                "side=" + width + // Доступ к ширине
                ", color='" + color + '\'' +
                ", filled=" + filled +
                '}';
    }
}


