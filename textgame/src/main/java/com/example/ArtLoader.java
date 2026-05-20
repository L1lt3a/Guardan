package com.example;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class ArtLoader {
    
    private static Random random = new Random(); //For future improvements, I plan to add a mystery plant box where you get a random flower

    private static List<String> files = Arrays.asList( //Not used yet but will be used for future
        "starterPlant1.txt",
        "starterPlant2.txt",
        "starterPlant3.txt"
    );

public static void show(String fileName) {
    try {
        InputStream stream = ArtLoader.class.getClassLoader().getResourceAsStream(fileName);
        if (stream == null) {
            System.out.println("This art didn't load :(  . . . " + fileName);
            return;
        }
        String lines = new String(stream.readAllBytes());
        System.out.println(lines);
    } catch (Exception e) { // just in case the ascii doesn't work or load, there is a backup message to make the game seem a little funny

        System.out.println("Unfortunately, the art iss currently taking it's beauty sleep...");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
        }
        

        System.out.println("OUT OF ORDER - just pretend there's a pretty rose here");

        e.printStackTrace();
    }
}

    public static void showRandom() {
        String file = files.get(random.nextInt(files.size()));
        show(file);
    }

}

