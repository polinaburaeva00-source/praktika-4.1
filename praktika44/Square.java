package praktika44;

public class Square extends Rectangle {
    public Square(double side) {
        super(side, side);  // Вызов конструктора Rectangle
    }

    @Override
    public String getType() {
        return "Square";
    }

    @Override
    public String toString() {
        return super.toString() + ", Side: " + super.getArea() / super.getPerimeter() * 4; // Поскольку все стороны равны
    }
}
