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
    
}
