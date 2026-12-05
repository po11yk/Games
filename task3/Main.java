package task3;

import task2.GameProgress;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class Main {
    public static void main(String[] args) {
        String saveDir = "/Users/po11yk/Games/savegames";
        String zipPath = saveDir + "/zip.zip";

        openZip(zipPath, saveDir);

        GameProgress progress = openProgress(saveDir + "/save2.dat");
        if (progress != null) {
            System.out.println("Загруженный прогресс: " + progress);
        }
    }

    public static void openZip(String zipFilePath, String destDir) {
        try (ZipInputStream zin = new ZipInputStream(new FileInputStream(zipFilePath))) {
            ZipEntry entry;
            while ((entry = zin.getNextEntry()) != null) {
                String fileName = entry.getName();
                File outputFile = new File(destDir, fileName);

                try (FileOutputStream fout = new FileOutputStream(outputFile)) {
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = zin.read(buffer)) > 0) {
                        fout.write(buffer, 0, length);
                    }
                    fout.flush();
                }
                zin.closeEntry();
                System.out.println("Распакован файл: " + outputFile.getPath());
            }
        } catch (IOException e) {
            System.out.println("Ошибка при распаковке архива: " + e.getMessage());
        }
    }

    public static GameProgress openProgress(String filePath) {
        GameProgress gameProgress = null;
        try (FileInputStream fis = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            gameProgress = (GameProgress) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Ошибка при загрузке прогресса: " + e.getMessage());
        }
        return gameProgress;
    }
}
