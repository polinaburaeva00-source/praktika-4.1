package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe.vosmoe;

public class Rectangle extends Shape {
    protected double width;  // Сделаем переменные protected
    protected double height; // Сделаем переменные protected

    public Rectangle(String color, boolean filled, double width, double height) {
        super(color, filled);
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "width=" + width +
                ", height=" + height +
                ", color='" + color + '\'' +
                ", filled=" + filled +
                '}';
    }
}
