package com.example;

public class Room {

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
