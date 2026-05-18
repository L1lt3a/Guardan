package com.example;

public class WeakAttack implements AttackStrategy{ //weaker attacks for weaker enemies
    public int attack() {return (int)(Math.random() * 50) + 20;} // this should cause around 20-50 damage to the player
    public String describe() {return "attacks you with slight force";}

}
