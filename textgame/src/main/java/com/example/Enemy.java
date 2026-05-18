package com.example;

public class Enemy {
    private String name;
    private int health;
    private int moneyDrop;
    private AttackStrategy attackStrategy;

    public Enemy(String name, int health, int moneyDrop, AttackStrategy attackStrategy) {
        this.name = name;
        this.health = health;
        this.moneyDrop = moneyDrop;
        this.attackStrategy = attackStrategy;
    }

    public String getName() {
        return name;
    }
    public int getHealth() {
        return health;
    }
    public int getMoneyDrop() {
        return moneyDrop;
    }
    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }

    public int doAttack() {
        System.out.println("The" + name + " " + attackStrategy.describe() + " ! ");
        return attackStrategy.attack();
    }

    

}