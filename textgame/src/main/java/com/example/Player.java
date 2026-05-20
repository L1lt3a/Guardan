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
    

    // PERSONAL NOTES:
//These are not used since I placed startCombat with player in GameManager.java because it's easier to me
// > but for future improvements and enhancements, I will use this for player traits/ skills features 

// public void takeDamage(int damage) {
//     health -= damage;

//     if (health < 0) {
//         health = 0;
//     }
// }

// public void heal(int amount) {
//     health += amount;

//     if (health > 1000) {
//         health = 1000;
//     }
// }

}
