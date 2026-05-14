package com.example;

import java.util.Scanner;




public class GameManager {
    private Scanner scanner;
    private Player player;

    public GameManager() {
        scanner = new Scanner(System.in);
    
    }

//--------------------------------------------------------------

    public void startGame() {


        ArtLoader.show("asciiArtFlower.txt");
        System.out.println(" GAME NAME GOES HERE ");
        System.out.println(" ------------------- ");
        System.out.println(" [Enter your name] ");

        String playerName = scanner.nextLine();

        player = new Player(playerName);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        System.out.println("Hi, " + player.getName() + "!"); //////

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        System.out.println(" It's nice to meet you. "); /////

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        System.out.println(player.getName() + "," + " you need to wake up."); //////

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        System.out.println(" space here or add loading ascii art "); ///////

        Room startingRoom = new Room(
            player.getName() + "'s " + "Bedroom",
            "Your coziest room, figurines and posters decorating the wall. "
        
        );

        startingRoom.displayRoom();

        gameLoop(); 

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {
        }

    }

    public void gameLoop() {
        boolean floating = true;

        while (floating) {


            System.out.println("\nWhat will you do?");
            System.out.println(" ");
            System.out.println(" ");
            System.out.println(" ");
            System.out.println(" ");

            String action = scanner.nextLine();

            switch (action) {
                
                case "1":
                System.out.println(" ");
                break;

                case "2":
                System.out.println(" ");
                break;
                
                case "3":
                System.out.println(" ");
                break;
                
                case "4":
                System.out.println(" ");
                break;
                
                case "5":
                System.out.println(" ");
                break;
                


            } 

        }
    }


} 
