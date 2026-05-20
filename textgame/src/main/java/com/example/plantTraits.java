package com.example;

public class plantTraits {
    
    public static Plants create(String name) {
        switch (name) {

    //My notes to consider:

        // stock.put("Daisy", 100);
        // stock.put("Cactus", 250);
        // stock.put("Tulip", 190);
        // stock.put("Daffodil", 300);
        // stock.put("Sunflower", 450);
        // stock.put("Orchids", 600);
        // stock.put("Hibiscus", 750);
        // stock.put("Vase of Cloud Flowers", 900);
        // stock.put("Magical Flower", 1000);

        //daisy, cactus, tulip, daffodil, sunflower, orchids, hibiscus. (My notes: Ask ai if these flowers have higher healing or damage/poison properties)

            case "Daisy":
            return new PlantDesign(new BasePlants("Daisy")) {
                public int getHpBonus() {
                    return 40;
                }
                public int getDamageBonus() { 
                    return 40; 
                }
                public String getDescription() {
                    return "Daisy [+40 HP, +40 dmg !BONUS!]";
                }
            };

            case "Cactus":
            return new PlantDesign(new BasePlants("Cactus")) {
                public int getHpBonus() {
                    return 35;
                }
                public int getDamageBonus() { 
                    return 35; 
                }
                public String getDescription() {
                    return "Cactus [ +35 HP, +35 dmg !BONUS!]";
                }
            };

            case "Tulip":
            return new PlantDesign(new BasePlants("Tulip")) {
                public int getHpBonus() {
                    return 15;
                }
                public int getDamageBonus() { 
                    return 50; 
                }
                public String getDescription() {
                    return "Tulip [ +15 HP, +50 dmg !BONUS!]";
                }
            };
            
            case "Daffodil":
            return new PlantDesign(new BasePlants("Daffodil")) {
                public int getHpBonus() {
                    return 20;
                }
                public int getDamageBonus() { 
                    return 70; 
                }
                public String getDescription() {
                    return "Daffodil [ +20 HP, +70 dmg !BONUS!]";
                }
            };

            case "Sunflower":
            return new PlantDesign(new BasePlants("Sunflower")) {
                public int getHpBonus() {
                    return 150;
                }
                public int getDamageBonus() { 
                    return 10; 
                }
                public String getDescription() {
                    return "Sunflower [ +150 HP, +10 dmg !BONUS!]";
                }
            };

            case "Orchids":
            return new PlantDesign(new BasePlants("Orchids")) {
                public int getHpBonus() {
                    return 200;
                }
                public int getDamageBonus() { 
                    return 15; 
                }
                public String getDescription() {
                    return "Orchids [ +200 HP, +15 dmg !BONUS!]";
                }
            };

            case "Hibiscus":
            return new PlantDesign(new BasePlants("Hibiscus")) {
                public int getHpBonus() {
                    return 500;
                }
                public int getDamageBonus() { 
                    return 5; 
                }
                public String getDescription() {
                    return "Hibiscus [ +500 HP, +5 dmg !BONUS!]";
                }
            };

            case "Vase of Cloud Flowers":
            return new PlantDesign(new BasePlants("Vase of Cloud Flowers")) {
                public int getHpBonus() {
                    return 150;
                }
                public int getDamageBonus() { 
                    return 250; 
                }
                public String getDescription() {
                    return "Vase of Cloud Flowers (aka Amsonia Blue Storm) [ +150 HP, +250 dmg !BONUS!]";
                }
            };

            case "Magical Flower":
            return new PlantDesign(new BasePlants("Magical Flower")) {
                public int getHpBonus() {
                    return 350;
                }
                public int getDamageBonus() { 
                    return 155; 
                }
                public String getDescription() {
                    return "Magical Flower [ +10 HP, +5 dmg !BONUS!]";
                }
            };



            //For no bonus as default/ return
            default:
            return new BasePlants(name);
        }

    }
    
}
