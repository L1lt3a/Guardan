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
        ArtLoader.show("title+desc.txt");
        
        System.out.println(" ------------------------------ ");
        System.out.println("       [Enter your name]        ");

        String playerName = scanner.nextLine();

        player = new Player(playerName);

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        System.out.println("Hi, " + player.getName() + "!"); //////

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        System.out.println(" Welcome to your own Garden! "); /////

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        System.out.println(player.getName() + "," + " We have many different flowers"); //////

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        System.out.println(" space here or add loading ascii art "); ///////

        // Room startingRoom = new Room(
        //     player.getName() + "'s " + "Whimsical Garden",
        //     " A magical garden where only you hold the key to enter. A place where you can pretend to photosynthesise with nature. "
        
        // );

        Room startingRoom = new Room(
            player.getName() + "'s " + "Starter House",
            " Your first house! Feel at home or upgrade with sufficient funds. "
        
        );

        startingRoom.displayRoom();

        gameLoop(); 

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
        }

    }

    public void gameLoop() {
        boolean running = true;

        while (running) {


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
        public void startCombat() {
            Enemy enemy = EnemyTypes.createRandom();
            int playerHealth = 1000;

            System.out.println("A dangerous, rabid " + enemy.getName() + " has been awakened ! ! !");

            while (enemy.isAlive() && playerHealth > 0) {
                System.out.println("Your HP: " + playerHealth + " ! " + enemy.getName() + enemy.getHealth());
                System.out.println("1. Attack?");
                System.out.println("2. Run?");

                String action = scanner.nextLine();

                switch (action) {

                }
            }
        }

} 
