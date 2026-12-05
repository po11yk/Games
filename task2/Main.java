package task2;

import java.io.*;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {
    public static void main(String[] args) {
        String saveDir = "/Users/po11yk/Games/savegames";

        GameProgress save1 = new GameProgress(100, 2, 1, 15.5);
        GameProgress save2 = new GameProgress(85, 5, 4, 142.0);
        GameProgress save3 = new GameProgress(40, 10, 12, 980.4);

        String path1 = saveDir + "/save1.dat";
        String path2 = saveDir + "/save2.dat";
        String path3 = saveDir + "/save3.dat";

        saveGame(path1, save1);
        saveGame(path2, save2);
        saveGame(path3, save3);

        List<String> filesToZip = Arrays.asList(path1, path2, path3);
        String zipPath = saveDir + "/zip.zip";

        zipFiles(zipPath, filesToZip);

        for (String filePath : filesToZip) {
            File file = new File(filePath);
            if (file.delete()) {
                System.out.println("Удален временный файл: " + filePath);
            } else {
                System.out.println("Не удалось удалить файл: " + filePath);
            }
        }
    }

    public static void saveGame(String filePath, GameProgress progress) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(progress);
            System.out.println("Сохранение записано: " + filePath);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении игры: " + e.getMessage());
        }
    }

    public static void zipFiles(String zipFilePath, List<String> files) {
        try (ZipOutputStream zout = new ZipOutputStream(new FileOutputStream(zipFilePath))) {
            for (String filePath : files) {
                File fileToZip = new File(filePath);
                try (FileInputStream fis = new FileInputStream(fileToZip)) {
                    ZipEntry entry = new ZipEntry(fileToZip.getName());
                    zout.putNextEntry(entry);

                    byte[] buffer = new byte[fis.available()];
                    fis.read(buffer);
                    zout.write(buffer);
                    zout.closeEntry();
                    System.out.println("Добавлен в архив: " + fileToZip.getName());
                } catch (IOException e) {
                    System.out.println("Ошибка при чтении файла для архивации: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка при создании архива: " + e.getMessage());
        }
    }
}
