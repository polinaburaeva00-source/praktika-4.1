package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe.vosmoe.devyatoe;

public class Chair extends Furniture {
    private double price; // Цена

    public Chair(String material, String color, double price) {
        super(material, color);
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Chair{" + super.toString() +
                ", price=" + price +
                '}';
    }
}

