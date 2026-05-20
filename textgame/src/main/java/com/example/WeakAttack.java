package com.example;

public class WeakAttack implements AttackStrategy{ //weaker attacks for weaker enemies
    public int attack() {return (int)(Math.random() * 41) + 30;} // this should cause around 30-70 damage to the player
    public String describe() {return "attacks you with slight force";}

}
