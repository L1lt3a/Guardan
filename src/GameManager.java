

import java.util.List;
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

        System.out.println(player.getName() + "," + " We have many different plants!"); //////

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }


        chooseStarterPlant();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        

        System.out.println("================================================"); ///////


            ArtLoader.show("starterHouse.txt");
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


        public void chooseStarterPlant() {
            System.out.println("\nAs promised, you can choose your first plant for free!");
            System.out.println("_______________________________________________________");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

            System.out.println("1. Daisy");
            ArtLoader.show("starterPlant1.txt");
            System.out.println("2. Cactus");
            ArtLoader.show("starterPlant2.txt");
            System.out.println("3. Tulip");
            ArtLoader.show("starterPlant3.txt");

            String choice = scanner.nextLine();
            String starterPlant = "";

            switch (choice) {
                case "1":
                starterPlant = "Daisy"; 
                break;

                case "2":
                starterPlant = "Cactus"; 
                break;

                case "3":
                starterPlant = "Tulip"; 
                break;

                default:
                System.out.println("...What? I don't know what to do with that...nevermind, I'll just give you a daisy.");
                starterPlant = "Daisy"; 
                
            }

            Plants plants = plantTraits.create(starterPlant);
            gameConfig.getInstance().addPlant(plants);
            System.out.println("Garden size = " + gameConfig.getInstance().getGarden().size());
            System.out.println("\nCongratulations! You now have the " + starterPlant + " as your first plant! ");

        }


    public void gameLoop() {
        boolean running = true;

        while (running) {

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

            System.out.println("\n > " + gameConfig.getInstance().getCurrentRoom() + " <");
            System.out.println("Balance: £" + gameConfig.getInstance().getMoney());
            System.out.println("\nWhat's your interest right now?");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

            System.out.println("1. Explore and find enemies?");
            System.out.println("2. View your magical garden? ");
            System.out.println("3. Visit plant shop? ");
            System.out.println("4. Check your balance? "); 
            System.out.println("5. Quit? ");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

            System.out.println("\nEnter the number of the action you want to do:");

            String action = scanner.nextLine();

            switch (action) {
                
                case "1":
                System.out.println(" ");
                startCombat();
                break;

                case "2":
                System.out.println(" ");
                showGardenMenu();
                break;
                
                case "3":
                System.out.println(" ");
                showShopMenu();
                break;
                
                case "4":
                System.out.println("You currently have: £" + gameConfig.getInstance().getMoney() + "\n Need more money? Find enemies to collect their loot!");
                break;
                
                case "5":
                System.out.println("===============================================================================================================================================");
                System.out.println("  ");
                System.out.println("  > Awh, it was nice having you here. Thanks for playing, " + player.getName() + "! Have a great day and I hope to see you soon, Goodbye! ");
                System.out.println("  ");
                System.out.println("===============================================================================================================================================");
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
            int playerHealth = 1000 + gameConfig.getInstance().getTotalHpBonus();
            

        try {
            Thread.sleep(700);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

            System.out.println("> A dangerous, rabid " + enemy.getName() + " has been awakened ! ! !");

        try {
            Thread.sleep(700);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

            while (enemy.isAlive() && playerHealth > 0) {
                System.out.println("> Your HP: " + playerHealth + " ! " + enemy.getName() + " " +
                 enemy.getHealth() + "HP");

        try {
            Thread.sleep(700);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

                System.out.println("1. Attack?");
                System.out.println("2. Run?");

                String action = scanner.nextLine();

                switch (action) {
                    case "1":
                    int playerDamage = (int)(Math.random()* 50) + 20 + gameConfig.getInstance().getTotalDamageBonus();
                    enemy.takeDamage(playerDamage);
                    System.out.println("> You used Insecticidal Soap Spray and deal " + playerDamage + " damage !");

                    if (enemy.isAlive()) {
                        int enemyDamage = enemy.doAttack();
                        playerHealth -= enemyDamage;
                        System.out.println("> Oh no! You took " + enemyDamage + " damage !");
                    }
                    break;

                    case "2":
                    System.out.println("> You ran away, safely!");
                    return;

                    default:
                    System.out.println("> You want to do what..? Uh... There's no action for that...  ");

                }
            }

            if (playerHealth <= 0) {
                System.out.println("====================================");
                System.out.println(" ");
                System.out.println("                :(                  ");
                System.out.println(" ");
                System.out.println("    > . . . Y O U  D I E D . . .    ");
                System.out.println(" ");
                System.out.println("====================================");
            }
             else {
                int earned = enemy.getMoneyDrop();
                gameConfig.getInstance().addMoney(earned);
                System.out.println("> You defended your garden from the " + enemy.getName() + "!");
                System.out.println("> You earned £" + earned + "!");
             }
        }

        public void showGardenMenu() {
            garden.display();
            System.out.println("\nInventory: " +gameConfig.getInstance().getInventory());

        try {
            Thread.sleep(700);
        } catch (InterruptedException ex) {
            System.getLogger(GameManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

            System.out.println("1. Use your plant from inventory? ");
            System.out.println("2. Exit?");

            String action = scanner.nextLine();
            switch (action) {

                case "1":
                List<String> inv = gameConfig.getInstance().getInventory();
                if (inv.isEmpty()) {
                    System.out.println("> Your invemtory is empty.");
                }
                else {
                    System.out.println("Which flower? (Enter name of plant exactly as is!)");
                    for (String f : inv) System.out.println("- " + f);
                    String choice = scanner.nextLine();
                    if (gameConfig.getInstance().removeFromInventory(choice)) {
                        Plants plants = plantTraits.create(choice);
                        gameConfig.getInstance().addPlant(plants);
                        System.out.println("Planted " + plants.getDescription());

                    }
                    else {
                        System.out.println("> It seems that you don't have the plant...");
                    }
                }
                break;

                case "2":
                break;
            }
        }


        public void showShopMenu() {
            shop.displayShop();
            String input = scanner.nextLine();
            try {
                int choice = Integer.parseInt(input);
                if (choice == 0) return;
                shop.buyPlant(choice, garden);

            } 
            catch (NumberFormatException e) {
                System.out.println("> Enter a number:");

            }
        }


} 
