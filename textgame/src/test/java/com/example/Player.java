package com.example;

public class Player{

    private String name;
    private int health;

    public Player(String name) {
        this.name = name;
        this.health = 1000;

    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }
    
public void takeDamage(int damage) {
    health -= damage;

    if (health < 0) {
        health = 0;
    }
}

public void heal(int amount) {
    health += amount;

    if (health > 1000) {
        health = 1000;
    }
}

}
