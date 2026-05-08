import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class task1 {
    public static void main(String[] args) {
        // Укажите путь к папке Games, которую вы создали вручную
        // Например: "D:/Games" для Windows
        String gamesDirPath = "C:/Users/andre/OneDrive/Рабочий стол/Games";

        // Лог для записи в temp.txt
        StringBuilder log = new StringBuilder();

        // 1. Создаём основные директории в Games
        createDirectory(gamesDirPath + "/src", log);
        createDirectory(gamesDirPath + "/res", log);
        createDirectory(gamesDirPath + "/savegames", log);
        createDirectory(gamesDirPath + "/temp", log);

        // 2. Внутри src создаём main и test
        createDirectory(gamesDirPath + "/src/main", log);
        createDirectory(gamesDirPath + "/src/test", log);

        // 3. В main создаём файлы Main.java и Utils.java
        createFile(gamesDirPath + "/src/main/Main.java", log);
        createFile(gamesDirPath + "/src/main/Utils.java", log);

        // 4. Внутри res создаём drawables, vectors, icons
        createDirectory(gamesDirPath + "/res/drawables", log);
        createDirectory(gamesDirPath + "/res/vectors", log);
        createDirectory(gamesDirPath + "/res/icons", log);

        // 5. В temp создаём файл temp.txt
        String tempFilePath = gamesDirPath + "/temp/temp.txt";
        createFile(tempFilePath, log);

        // 6. Записываем лог в файл temp.txt
        writeLogToFile(tempFilePath, log);
    }

    // Метод для создания директории
    private static void createDirectory(String path, StringBuilder log) {
        File dir = new File(path);
        if (dir.mkdir()) {
            log.append("Директория создана: ").append(path).append("\n");
        } else {
            log.append("Не удалось создать директорию: ").append(path).append("\n");
        }
    }

    // Метод для создания файла
    private static void createFile(String path, StringBuilder log) {
        File file = new File(path);
        try {
            if (file.createNewFile()) {
                log.append("Файл создан: ").append(path).append("\n");
            } else {
                log.append("Файл уже существует или не создан: ").append(path).append("\n");
            }
        } catch (IOException e) {
            log.append("Ошибка при создании файла ").append(path)
                    .append(": ").append(e.getMessage()).append("\n");
        }
    }

    // Метод для записи лога в temp.txt
    private static void writeLogToFile(String tempFilePath, StringBuilder log) {
        try (FileWriter writer = new FileWriter(tempFilePath)) {
            writer.write(log.toString());
            System.out.println("Лог успешно записан в " + tempFilePath);
        } catch (IOException e) {
            System.out.println("Ошибка при записи лога: " + e.getMessage());
        }
    }
}