package org.example;

import java.nio.file.Files;
import java.nio.file.Path;

public class FileTask implements Runnable {

    private final Path file;

    public FileTask(Path file) {
        this.file = file;
    }

    @Override
    public void run() {
        try {
            System.out.println(
                    Thread.currentThread().getName()
                            + " processing " + file.getFileName()
            );

            String content = Files.readString(file);
            System.out.println(content);
            Thread.sleep(1000);

            System.out.println(
                    Thread.currentThread().getName()
                            + " finished " + file.getFileName()
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("Error processing " + file + ": " + e.getMessage());
        }
    }
}
