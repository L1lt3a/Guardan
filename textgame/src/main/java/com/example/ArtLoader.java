package com.example;

import java.util.*;

public class ArtLoader {
    
    private static Random random = new Random();

    private static List<String> files = Arrays.asList(
        "asciiArtFlower.txt"
    );

    public static void show(String fileName) {
          try {
        System.out.println("DEBUG: loading file -> " + fileName);

        java.nio.file.Path path = java.nio.file.Paths.get("resources", fileName);

        System.out.println("DEBUG: full path -> " + path.toAbsolutePath());

        java.util.List<String> lines = java.nio.file.Files.readAllLines(path);

        System.out.println("DEBUG: file lines = " + lines.size());

        for (String line : lines) {
            System.out.println(line);
        }

    } catch (Exception e) {
        System.out.println("FAILED TO LOAD ASCII FILE");
        e.printStackTrace();
    }
}
    //     try {
    //         java.nio.file.Path path = java.nio.file.Paths.get("resources" + fileName);
    //         System.out.println("Looking for: " + path.toAbsolutePath());
    //         String content = java.nio.file.Files.readString(path);
                
    //         System.out.println(content);

    //         Thread.sleep(800);

    //     } catch (Exception e) {
    //         System.out.println("The art is taking it's beauty sleep, unable to load.");
    //         e.printStackTrace();
    //     }
    // }

    public static void showRandom() {
        String file = files.get(random.nextInt(files.size()));
        System.out.println("hiiii test");
        show(file);
    }

}
