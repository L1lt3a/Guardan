package com.example;

public class plantTraits {
    
    public static Plants create(String name) {
        switch (name) {


            case "Daisy":
            return new PlantDesign(new BasePlants("Daisy")) {
                public int getHpBonus() {
                    return 10;
                }
                public int getDamageBonus() { 
                    return 5; 
                }
                public String getDescription() {
                    return "Daisy [+10 HP, +5 dmg !BONUS!]";
                }
            };

            
            //For no bonus as default/ return
            default:
            return new BasePlants(name);
        }

    }
    
}
