package com.example;

import java.util.Random;

public class EnemyTypes { //I may have used factory for this 
    private static Random random = new Random();

    public static Enemy createRandom() {
        int roll = random.nextInt(3);
        switch (roll) {
            case 0: return new Enemy("Knight Juste Thibault the mighty 8ft Beetle", 250, 100, new WeakAttack());
            case 1: return new Enemy("Duke Francis Edward Hampton II of York the 5ft flying wasp", 350, 350, new StrongAttack());
            case 2: return new Enemy("King Lancelot Richard Arthur Lionel Warner IV the 12ft spider mite", 600, 625, new StrongAttack());    
            default: return new Enemy("Knight Juste Thibault the mighty 8ft Beetle", 250, 100, new WeakAttack());
        }

    }
    
}
