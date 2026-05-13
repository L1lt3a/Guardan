import java.util.Scanner;

public class GameManager {
    private Scanner scanner;
    private Player player;

    public GameManager() {
        scanner = new Scanner(System.in);
    
    }

    public void startGame() {

        System.out.println(" GAME NAME GOES HERE ");
        System.out.println(" THE (room name stuff) ");
        System.out.println(" [Enter your name] ");

        String playerName = scanner.nextLine();

        player = new Player(playerName);

        System.out.println("/nHey, " + player.getName() + "...");
        System.out.println(player.getName() + "." + " You need to wake up.");

        Room startingRoom = new Room(
            player.getName() + "'s " + "Bedroom",
            "Your comfiest and favourite room, the bedroom."
        
        );

        startingRoom.displayRoom();

        gameLoop(); 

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
