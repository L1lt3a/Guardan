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
        System.out.println(" Who are you? [Enter your name] ");

        String playerName = scanner.nextLine();

        player = new Player(playerName);

        System.out.println("/nHey, " + player.getName() + "...");

        Room startingRoom = new Room(
            "ROOM NAME COMES HERE TOO",
            "ROOM DESCRIPTION - short"
        
        );

        startingRoom.displayRoom();

        gameLoop(); //add game loop after below

    }
} 
