import java.io.IOException;
import java.nio.file.*;
import java.time.Duration;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        long startTime =System.currentTimeMillis();
        System.out.println("Начало работы: "+startTime+"mc");
        List<Path> files = List.of(
                Paths.get("C:/ahmad31/example_copy.txt"),
                Paths.get("C:/ahmad31/diab_copy.txt"),
                Paths.get("C:/ahmad31/diab1.txt")
        );

        Path destinationDir = Paths.get("C:/ahmad4");

        ExecutorService executor = Executors.newFixedThreadPool(3); // 3 потока

        try {
            Files.createDirectories(destinationDir);

            for (Path file : files) {
                executor.submit(() -> {
                    try {
                        Path destination = destinationDir.resolve(file.getFileName());
                        Files.copy(file, destination, StandardCopyOption.REPLACE_EXISTING);
                        System.out.println("Скопирован: " + file.getFileName());
                        System.out.println("Файли успешно скопирован!");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }
        long endTime =System.currentTimeMillis();
        System.out.println("Программа завершена в:"+endTime+"mc");

        long duration =endTime -startTime;
        System.out.println("Общее время работы: "+ duration+" mc");
    }
}