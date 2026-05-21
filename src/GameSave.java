package src;

import java.io.*;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class GameSave {
    public static void main(String[] args) {
        String savegamesPath = "C:/Users/andre/Games/savegames";
        new File(savegamesPath).mkdirs();

        List<GameProgress> saves = List.of(
                new GameProgress(100, 5, 2, 15.3),
                new GameProgress(80, 8, 3, 22.7),
                new GameProgress(50, 3, 1, 7.2)
        );

        List<String> saveFiles = List.of(
                savegamesPath + "/save1.dat",
                savegamesPath + "/save2.dat",
                savegamesPath + "/save3.dat"
        );

        for (int i = 0; i < saves.size(); i++) {
            saveGame(saveFiles.get(i), saves.get(i));
        }

        String zipPath = savegamesPath + "/saves.zip";
        zipFiles(zipPath, saveFiles);

        for (String filePath : saveFiles) {
            File file = new File(filePath);
            if (file.delete()) {
                System.out.println("Deleted: " + filePath);
            } else {
                System.out.println("Failed to delete: " + filePath);
            }
        }

        openZip(zipPath, savegamesPath);

        GameProgress loaded = openProgress(saveFiles.get(0));
        if (loaded != null) {
            System.out.println("Loaded save: " + loaded);
        } else {
            System.out.println("Failed to load save.");
        }
    }

    private static void saveGame(String filePath, GameProgress progress) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(progress);
            System.out.println("Saved: " + filePath);
        } catch (IOException e) {
            System.err.println("Error saving " + filePath + ": " + e.getMessage());
        }
    }

    private static void zipFiles(String zipPath, List<String> filesToZip) {
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipPath))) {
            for (String filePath : filesToZip) {
                File file = new File(filePath);
                if (!file.exists()) continue;
                try (FileInputStream fis = new FileInputStream(file)) {
                    zos.putNextEntry(new ZipEntry(file.getName()));
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = fis.read(buffer)) >= 0) {
                        zos.write(buffer, 0, length);
                    }
                    zos.closeEntry();
                    System.out.println("Zipped: " + file.getName());
                } catch (IOException e) {
                    System.err.println("Error zipping " + filePath + ": " + e.getMessage());
                }
            }
            System.out.println("Archive created: " + zipPath);
        } catch (IOException e) {
            System.err.println("Error creating archive: " + e.getMessage());
        }
    }

    private static void openZip(String zipFilePath, String extractToPath) {
        File destDir = new File(extractToPath);
        destDir.mkdirs();
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFilePath))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                File newFile = new File(destDir, entry.getName());
                new File(newFile.getParent()).mkdirs();
                try (FileOutputStream fos = new FileOutputStream(newFile)) {
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = zis.read(buffer)) > 0) {
                        fos.write(buffer, 0, length);
                    }
                }
                zis.closeEntry();
                System.out.println("Extracted: " + newFile.getAbsolutePath());
            }
            System.out.println("Extraction complete.");
        } catch (IOException e) {
            System.err.println("Error extracting archive: " + e.getMessage());
        }
    }

    private static GameProgress openProgress(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Object obj = ois.readObject();
            if (obj instanceof GameProgress) {
                return (GameProgress) obj;
            }
            System.err.println("File does not contain GameProgress object");
            return null;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error deserializing: " + e.getMessage());
            return null;
        }
    }
}

class GameProgress implements Serializable {
    private static final long serialVersionUID = 1L;
    private int health;
    private int weapons;
    private int lvl;
    private double distance;

    public GameProgress(int health, int weapons, int lvl, double distance) {
        this.health = health;
        this.weapons = weapons;
        this.lvl = lvl;
        this.distance = distance;
    }

    @Override
    public String toString() {
        return "GameProgress{health=" + health + ", weapons=" + weapons
                + ", lvl=" + lvl + ", distance=" + distance + "}";
    }
}
