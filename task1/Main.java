package task1;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        String basePath = "/Users/po11yk/Games";
        StringBuilder log = new StringBuilder();

        List<String> directories = Arrays.asList(
                basePath + "/src",
                basePath + "/res",
                basePath + "/savegames",
                basePath + "/temp",
                basePath + "/src/main",
                basePath + "/src/test",
                basePath + "/res/drawables",
                basePath + "/res/vectors",
                basePath + "/res/icons"
        );

        for (String dirPath : directories) {
            File dir = new File(dirPath);
            if (dir.mkdir()) {
                log.append("Директория создана: ").append(dirPath).append("\n");
            } else {
                log.append("Не удалось создать директорию (возможно, она уже существует): ")
                        .append(dirPath).append("\n");
            }
        }

        List<String> files = Arrays.asList(
                basePath + "/src/main/Main.java",
                basePath + "/src/main/Utils.java",
                basePath + "/temp/temp.txt"
        );

        for (String filePath : files) {
            File file = new File(filePath);
            try {
                if (file.createNewFile()) {
                    log.append("Файл создан: ").append(filePath).append("\n");
                } else {
                    log.append("Не удалось создать файл (возможно, он уже существует): ")
                            .append(filePath).append("\n");
                }
            } catch (IOException e) {
                log.append("Ошибка при создании файла ").append(filePath)
                        .append(": ").append(e.getMessage()).append("\n");
            }
        }

        try (FileWriter writer = new FileWriter(basePath + "/temp/temp.txt", false)) {
            writer.write(log.toString());
            writer.flush();
            System.out.println("Установка завершена. Лог записан в temp.txt");
        } catch (IOException e) {
            System.out.println("Ошибка записи лога: " + e.getMessage());
        }
    }
}
