package com.example;

import java.util.ArrayList;
import java.util.List;



public class Garden {
    
    private List<String> plants;
    private List<GardenObserver> observers;

    public Garden() {
        plants = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public void addObservers(GardenObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (GardenObserver observer : observers) {
            observer.onGardenUpdate(plants);
        }
    }

    public void plantPlant(String plant) {
        plants.add(plant);
        System.out.println("Planted " + plant + "!");
        notifyObservers(); //auto updates the garden
    }

    public void display() {
        System.out.println("\n*=== Your Garden ===* ");

        if (plants.isEmpty()) {
            System.out.println("Your garden can't be a garden without plants! \nBuy some in the shop");
        }
        else {
            for (int i = 0; i < plants.size(); i++) {
                System.out.println(" " + (i + 1) + ". " + plants.get(i));
            }
        }
        System.out.println(">========================================================<");
    }

    public List<String> getPlants() { return plants;}

}
