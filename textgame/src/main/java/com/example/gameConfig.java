package com.example;

import java.util.ArrayList;
import java.util.List;



public class gameConfig {

    private static gameConfig instance;

    private int money;
    private List<String> garden;
    private List<String> inventory; //maybe rename to purse or pocket if no time to code other plans
    private String currentRoom; //if unable to finish inside house room then change to currenthouse 


    private gameConfig() {
        money = 0;
        garden = new ArrayList<>();
        inventory = new ArrayList<>();
        currentRoom = "Starter House";
    }

    public static gameConfig getInstance() {
        if (instance == null) {
            instance = new gameConfig();
        }
        return instance;
    }

    //---------------------------------------------------MONEY CONFIG------------------
    public int getMoney() {
        return money; 
    }

    public void addMoney(int amount) {
        money += amount; 
    }
    
    public boolean spendMoney(int amount) {
        if (money >= amount) {
            money -= amount;
            return true;
        }
        System.out.println("You're broke... :( ");
        return false;
    }
    
    // REMINDER FOR GAMEMANAGER:
    // GameConfig.getInstance().addMoney(e.g 20);
    // GameConfig.getInstance().getMoney();


    //----------------------------------------------GARDEN INVENTORY CONFIG--------------------
    public List<String> getGarden() {
        return garden;
    }

    public void addPlant(String plant) {
        garden.add(plant);
    }

    //---------------------------------------------------INVENTORY/ PURSE CONFIG----------
    public List<String> getInventory() {
        return inventory;
    }

    public void addToInventory(String item) {
        inventory .add(item); 
    }

    public boolean removeFromInventory(String item) {
        return inventory.remove(item);
    }

    //----------------------------------ROOM/ HOUSE CONFIG-------------------------
    public String getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(String room) {
        currentRoom = room;
    }


}
