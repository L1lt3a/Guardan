package com.example;

public class playerTest {
    
    public void testPlayerHealth() {
        Player player = new Player("-player name-");
        player.takeDamage(25); //1000 hp - 25 dmg = 975 hp (check)

    }
}
