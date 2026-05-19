package com.example;

import java.util.Scanner;




public class GameManager {
    private Scanner scanner;
    private Player player;
    private Garden garden;
    private Shop shop;

    public GameManager() {
        scanner = new Scanner(System.in);
        garden = new Garden();
        shop = new Shop();

        //my observer for garden
        garden.addObservers(plants -> 
            System.out.println("-Garden has " + plants.size() + " plant/s-"));
    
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

            System.out.println("\n > " + gameConfig.getInstance().getCurrentRoom() + " <");
            System.out.println("Balance: £" + gameConfig.getInstance().getMoney());
            System.out.println("\nWhat's your interest right now?");
            System.out.println("1. Explore and find enemies?");
            System.out.println("2. View your magical garden? ");
            System.out.println("3. Shop houses? ");
            System.out.println("4. Check your balance? "); 
            System.out.println("5. Quit? ");
            System.out.println("\nEnter the number of the action you want to do:");

            String action = scanner.nextLine();

            switch (action) {
                
                case "1":
                System.out.println(" ");
                startCombat();
                break;

                case "2":
                System.out.println(" ");
              //  showGardenMenu();
                break;
                
                case "3":
                System.out.println(" ");
              //  showShopMenu();
                break;
                
                case "4":
                System.out.println("You currently have: £" + gameConfig.getInstance().getMoney() + "\n Need more money? Find enemies to collect their loot!");
                break;
                
                case "5":
                System.out.println("Awh, it was nice having you here. Thanks for playing " + player.getName() + "! Have a great day and I hope to see you soon, Goodbye! ");
                ArtLoader.show("endTitle.txt");
                ArtLoader.show("asciiArtFlower.txt");            
                running = false;
                break;
                
                default:
                System.out.println(" You want to do what..? Uh... There's no action for that... pick 1-5! ");
                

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
                    case "1":
                    int playerDamage = (int)(Math.random()* 50) + 20;
                    enemy.takeDamage(playerDamage);
                    System.out.println("You used Insecticidal Soap Spray and deal " + playerDamage + " damage !");

                    if (enemy.isAlive()) {
                        int enemyDamage = enemy.doAttack();
                        playerHealth -= enemyDamage;
                        System.out.println("Oh no! You took " + enemyDamage + " damage !");
                    }
                    break;

                    case "2":
                    System.out.println("You ran away!");

                    default:
                    System.out.println(" You want to do what..? Uh... There's no action for that...  ");

                }
            }

            if (playerHealth <= 0) {
                System.out.println(". . . Y O U  D I E D . . .");
            }
             else {
                int earned = enemy.getMoneyDrop();
                gameConfig.getInstance().addMoney(earned);
                System.out.println("You defended your garden from the " + enemy.getName() + "!");
                System.out.println("You earned £" + earned + "!");
             }
        }

        


} 
