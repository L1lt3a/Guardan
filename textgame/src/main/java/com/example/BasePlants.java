package com.example;

public class BasePlants implements Plants {
    private String name;

    public BasePlants(String name) {
        this.name = name;
    }
     
    public String getName() {
        return name;
    }
    public int getHpBonus() {
        return 0;
    } 
    public int getDamageBonus() {
        return 0;
    }
    public String getDescription() {
        return name;
    }

}
