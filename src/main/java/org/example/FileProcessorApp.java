package org.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

public class FileProcessorApp {

    public void process() {

        Path directory = Path.of("./files");

        int threadCount = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        try (Stream<Path> paths = Files.list(directory)) {

            List<Path> files = paths
                    .filter(Files::isRegularFile)
                    .toList();

            for (Path file : files) {
                executor.submit(new FileTask(file));
                System.out.println("ssss");
            }

        } catch (Exception e) {
            System.out.println("Main error: " + e.getMessage());
        } finally {
            executor.shutdown();
            try {
                if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("All tasks finished.");
    }
}
