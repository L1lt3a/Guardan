package com.example;

public abstract class PlantDesign implements Plants{
    protected Plants plant;

    public PlantDesign(Plants plant) {
        this.plant = plant;
    }

    public String getName() {
        return plant.getName();
    }
    public int getHpBonus() {
        return plant.getHpBonus();
    } 
    public int getDamageBonus() {
        return plant.getDamageBonus();
    }
    public String getDescription() {
        return plant.getDescription();
    }


}
