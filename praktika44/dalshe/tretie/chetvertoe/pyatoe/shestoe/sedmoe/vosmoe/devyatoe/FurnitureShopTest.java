package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe.vosmoe.devyatoe;

public class FurnitureShopTest {
    public static void main(String[] args) {
        // Создаем магазин мебели
        FurnitureShop shop = new FurnitureShop();

        // Создаем мебель
        Chair chair1 = new Chair("Wood", "Brown", 150.0);
        Chair chair2 = new Chair("Plastic", "Black", 80.0);
        Table table = new Table("Glass", "Clear", 300.0);
        Sofa sofa = new Sofa("Fabric", "Gray", 500.0);

        // Добавляем мебель в магазин
        shop.addFurniture(chair1);
        shop.addFurniture(chair2);
        shop.addFurniture(table);
        shop.addFurniture(sofa);

        // Отображаем ассортимент мебели
        System.out.println("Ассортимент мебели в магазине:");
        shop.displayFurniture();

        // Вычисляем общую стоимость
        double totalPrice = shop.calculateTotalPrice();
        System.out.printf("Общая стоимость всей мебели: %.2f\n", totalPrice);
    }
}

