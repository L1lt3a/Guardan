import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class ArtLoader {
    
    private static Random random = new Random();

    private static List<String> files = Arrays.asList(
        "asciiArtFlower.txt"
    );

    public static void show(String filePath) {
        try {
            String content = Files.readString(Paths.get(filePath));
            System.out.println(content);

            Thread.sleep(800);

        } catch (IOException | InterruptedException e) {
            System.out.println("The art is taking it's beauty sleep, unable to load.");
        }
    }

    public static void showRandom() {
        String file = files.get(random.nextInt(files.size()));
        show(file);
    }

}
