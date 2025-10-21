package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe.vosmoe.devyatoe;

public class Table extends Furniture {
    private double price; // Цена

    public Table(String material, String color, double price) {
        super(material, color);
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Table{" + super.toString() +
                ", price=" + price +
                '}';
    }
}

