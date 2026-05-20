package com.example;

public class StrongAttack implements AttackStrategy{ // Strong attack for powerful enemies
    public int attack() {return (int)(Math.random() * 141) + 60;} // this should cause around 60-200 damage to the player
    public String describe() {return "summoned a powerful magic against you";}    
    
}
