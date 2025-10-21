package praktika44.dalshe.tretie.chetvertoe.pyatoe.shestoe.sedmoe.vosmoe.devyatoe;

import java.util.ArrayList;

public class FurnitureShop {
    private ArrayList<Furniture> furnitureList;

    public FurnitureShop() {
        furnitureList = new ArrayList<>();
    }

// Метод для добавления мебели
public void addFurniture(Furniture furniture) {
    furnitureList.add(furniture);
}

    // Метод для отображения ассортимента мебели
    public void displayFurniture() {
        for (Furniture furniture : furnitureList) {
            System.out.println(furniture);
        }
    }

    // Метод для подсчета общей стоимости мебели
    public double calculateTotalPrice() {
        double total = 0;
        for (Furniture furniture : furnitureList) {
            total += furniture.getPrice();
        }
        return total;
    }
}


