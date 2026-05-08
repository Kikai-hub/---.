import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class GameLoader {
    public static void main(String[] args) {
        // Пути к архиву и папке для распаковки (пример)
        String zipPath = "C:/Users/andre/OneDrive/Рабочий стол/Games/savegames/saves.zip";
        String extractDir = "C:/Users/andre/OneDrive/Рабочий стол/Games/savegames";

        // Распаковываем архив
        openZip(zipPath, extractDir);

        // После распаковки загружаем один из файлов (например, save1.dat)
        String saveFile = extractDir + "/save1.dat";
        GameProgress progress = openProgress(saveFile);
        if (progress != null) {
            System.out.println("Загруженное сохранение: " + progress);
        } else {
            System.out.println("Не удалось загрузить сохранение.");
        }
    }

    /**
     * Распаковывает zip-архив в указанную папку.
     * @param zipFilePath путь к архиву
     * @param extractToPath папка назначения
     */
    public static void openZip(String zipFilePath, String extractToPath) {
        File destDir = new File(extractToPath);
        if (!destDir.exists()) {
            destDir.mkdirs();
        }

        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFilePath))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                String fileName = entry.getName();
                File newFile = new File(destDir, fileName);

                // Создаём все родительские папки
                new File(newFile.getParent()).mkdirs();

                // Записываем содержимое файла
                try (FileOutputStream fos = new FileOutputStream(newFile)) {
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = zis.read(buffer)) > 0) {
                        fos.write(buffer, 0, length);
                    }
                }
                zis.closeEntry();
                System.out.println("Распакован: " + newFile.getAbsolutePath());
            }
            System.out.println("Распаковка завершена.");
        } catch (IOException e) {
            System.err.println("Ошибка при распаковке архива: " + e.getMessage());
        }
    }

    public static GameProgress openProgress(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Object obj = ois.readObject();
            if (obj instanceof GameProgress) {
                return (GameProgress) obj;
            } else {
                System.err.println("Файл не содержит объект GameProgress");
                return null;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Ошибка при десериализации: " + e.getMessage());
            return null;
        }
    }
}