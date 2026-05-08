import java.io.*;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class GameSaver {
    public static void main(String[] args) {
        String savegamesPath = "C:/Users/andre/OneDrive/Рабочий стол/Games/savegames";
        File saveDir = new File(savegamesPath);
        if (!saveDir.exists()) {
            saveDir.mkdirs();
        }

        GameProgress progress1 = new GameProgress(100, 5, 2, 15.3);
        GameProgress progress2 = new GameProgress(80, 8, 3, 22.7);
        GameProgress progress3 = new GameProgress(50, 3, 1, 7.2);

        String saveFile1 = savegamesPath + "/save1.dat";
        String saveFile2 = savegamesPath + "/save2.dat";
        String saveFile3 = savegamesPath + "/save3.dat";

        saveGame(saveFile1, progress1);
        saveGame(saveFile2, progress2);
        saveGame(saveFile3, progress3);

        List<String> filesToZip = List.of(saveFile1, saveFile2, saveFile3);
        String zipPath = savegamesPath + "/saves.zip";
        zipFiles(zipPath, filesToZip);

        for (String filePath : filesToZip) {
            File file = new File(filePath);
            if (file.delete()) {
                System.out.println("Удалён файл: " + filePath);
            } else {
                System.out.println("Не удалось удалить файл: " + filePath);
            }
        }
    }

    public static void saveGame(String filePath, GameProgress progress) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(progress);
            System.out.println("Сохранение записано: " + filePath);
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении " + filePath + ": " + e.getMessage());
        }
    }

    public static void zipFiles(String zipPath, List<String> filesToZip) {
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipPath))) {
            for (String filePath : filesToZip) {
                File file = new File(filePath);
                if (!file.exists()) continue;

                try (FileInputStream fis = new FileInputStream(file)) {
                    ZipEntry entry = new ZipEntry(file.getName());
                    zos.putNextEntry(entry);

                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = fis.read(buffer)) >= 0) {
                        zos.write(buffer, 0, length);
                    }
                    zos.closeEntry();
                    System.out.println("Файл добавлен в архив: " + file.getName());
                } catch (IOException e) {
                    System.err.println("Ошибка при упаковке файла " + filePath + ": " + e.getMessage());
                }
            }
            System.out.println("Архив создан: " + zipPath);
        } catch (IOException e) {
            System.err.println("Ошибка при создании архива: " + e.getMessage());
        }
    }
}