package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe.vosmoe;

public class ShapeTest {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];

        shapes[0] = new Circle("Red", true, 5);
        shapes[1] = new Rectangle("Blue", false, 4, 6);
        shapes[2] = new Square("Green", true, 3);

        for (Shape shape : shapes) {
            System.out.println(shape);
            System.out.println("Area: " + shape.getArea());
            System.out.println("Perimeter: " + shape.getPerimeter());
        }
    }
}

