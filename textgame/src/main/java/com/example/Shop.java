package com.example;

import java.util.LinkedHashMap;
import java.util.Map;

public class Shop {
    private Map<String, Integer> stock;

    public Shop() {
        stock = new LinkedHashMap<>();
        stock.put("Daisy", 100);
        ArtLoader.show("starterPlant1.txt");
        stock.put("Cactus", 250);
        ArtLoader.show("starterPlant2.txt");
        stock.put("Tulip", 190);
        ArtLoader.show("starterPlant3.txt");
        stock.put("Daffodil", 300);
        ArtLoader.show("daffodil.txt");
        stock.put("Sunflower", 450);
        ArtLoader.show("sunflower.txt");
        stock.put("Orchids", 600);
        ArtLoader.show("orchids.txt");
        stock.put("Hibiscus", 750);
        ArtLoader.show("hibiscus.txt");
        stock.put("Vase of Cloud Flowers", 900);
        ArtLoader.show("cloudF.txt");
        stock.put("Magical Flower", 1000);
        ArtLoader.show("magicF.txt");
    }

    public void displayShop() {
        System.out.println("\n*=== S H O P ===*");
        System.out.println("\n> Welcome! We have many plants in stock!");
        System.out.println("Balance: £" + gameConfig.getInstance().getMoney());
        System.out.println("_______________________________________________");
        int i = 1;
        for (Map.Entry<String, Integer> entry: stock.entrySet()) {
            System.out.println(" " + i + ". " + entry.getKey() + " - £" + entry.getValue());
            i++;
        }
        
        System.out.println(" 0. Exit Shop?");
        System.out.println("_______________________________________________");


    }

    public boolean buyPlant(int choice, Garden garden) {
        String[] keys = stock.keySet().toArray(new String[0]);
        if (choice < 1 || choice > keys.length) {
            System.out.println("Can't do that...");
            return false;
        }
        String plant = keys[choice - 1];
        int price = stock.get(plant);

        if (gameConfig.getInstance().spendMoney(price)) {
            gameConfig.getInstance().addToInventory(plant);
            System.out.println(" Successfully purchased " + plant + " for £" + price );
            return true;
        }
        return false;

    }


    
}
