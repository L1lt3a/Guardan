package com.example;

public class BasePlants implements Plants {
    private String name;

    public BasePlants(String name) { //base plants is the foundation of the plants (the name and traits, etc...)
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
