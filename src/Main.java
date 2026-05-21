package src;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String gamesDir = "C:/Users/andre/Games";

        StringBuilder log = new StringBuilder();

        List<String> directories = List.of(
                gamesDir + "/src",
                gamesDir + "/res",
                gamesDir + "/savegames",
                gamesDir + "/temp",
                gamesDir + "/src/main",
                gamesDir + "/src/test",
                gamesDir + "/res/drawables",
                gamesDir + "/res/vectors",
                gamesDir + "/res/icons"
        );

        for (String dir : directories) {
            createDirectory(dir, log);
        }

        List<String> files = List.of(
                gamesDir + "/src/main/Main.java",
                gamesDir + "/src/main/Utils.java",
                gamesDir + "/temp/temp.txt"
        );

        for (String file : files) {
            createFile(file, log);
        }

        writeLogToFile(gamesDir + "/temp/temp.txt", log);
    }

    private static void createDirectory(String path, StringBuilder log) {
        File dir = new File(path);
        if (dir.mkdir()) {
            log.append("Directory created: ").append(path).append("\n");
        } else {
            log.append("Failed to create directory: ").append(path).append("\n");
        }
    }

    private static void createFile(String path, StringBuilder log) {
        File file = new File(path);
        try {
            if (file.createNewFile()) {
                log.append("File created: ").append(path).append("\n");
            } else {
                log.append("File already exists: ").append(path).append("\n");
            }
        } catch (IOException e) {
            log.append("Error creating file ").append(path)
                    .append(": ").append(e.getMessage()).append("\n");
        }
    }

    private static void writeLogToFile(String path, StringBuilder log) {
        try (FileWriter writer = new FileWriter(path)) {
            writer.write(log.toString());
            System.out.println("Log written to " + path);
        } catch (IOException e) {
            System.err.println("Error writing log: " + e.getMessage());
        }
    }
}
