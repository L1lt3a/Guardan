package com.example;

import java.util.LinkedHashMap;
import java.util.Map;

public class Shop {
    private Map<String, Integer> stock;

    public Shop() {
        stock = new LinkedHashMap<>();
        stock.put("Daisy", 100);
        stock.put("Cactus", 250);
        stock.put("Tulip", 190);
        stock.put("Daffodil", 300);
        stock.put("Sunflower", 450);
        stock.put("Orchids", 600);
        stock.put("Hibiscus", 750);
        stock.put("Vase of Cloud Flowers", 900);
        stock.put("Magical Flower", 1000);
    }

    public void didsplayShop() {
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
