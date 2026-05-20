package com.example;

public class Room {  //rename to place to avoid confusion

    //This is not entirely used in my game but I will add in the future for future development

    private String roomName;
    private String description;

    public Room(String roomName, String description) {
        this.roomName = roomName;
        this.description = description;
    }

    public void displayRoom() {

        System.out.println("\n<===* " + roomName + " *===>");
        System.out.println("description");
    }
    
    

}
