package com.example;

public class StrongAttack implements AttackStrategy{ // Strong attack for powerful enemies
    public int attack() {return (int)(Math.random() * 150) + 60;} // this should cause around 20-50 damage to the player
    public String describe() {return "summoned a powerful magic against you";}    
    
}
