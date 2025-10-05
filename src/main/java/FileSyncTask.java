import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.concurrent.atomic.AtomicBoolean;

interface Task {
    void start();
    void stop();
}

public class FileSyncTask implements Task {
    private final Path sourceDir;
    private final Path targetDir;
    private final AtomicBoolean running = new AtomicBoolean(false);
    private Thread syncThread;

    public FileSyncTask(String sourcePath, String targetPath) {
        this.sourceDir = Paths.get(sourcePath);
        this.targetDir = Paths.get(targetPath);
    }

    @Override
    public void start() {
        if (running.get()) return;
        running.set(true);

        syncThread = new Thread(() -> {
            System.out.println("File synchronization started...");
            while (running.get()) {
                try {
                    Files.walkFileTree(sourceDir, new SimpleFileVisitor<>() {
                        @Override
                        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                            if (!running.get()) return FileVisitResult.TERMINATE;

                            Path relativePath = sourceDir.relativize(file);
                            Path targetFile = targetDir.resolve(relativePath);

                            Files.createDirectories(targetFile.getParent());

                            Files.copy(file, targetFile, StandardCopyOption.REPLACE_EXISTING);

                            System.out.println("Synchronized: " + file);
                            return FileVisitResult.CONTINUE;
                        }
                    });

                    Thread.sleep(5000);

                } catch (IOException | InterruptedException e) {
                    System.out.println("Error during file synchronization: " + e.getMessage());
                    running.set(false);
                }
            }
            System.out.println("File synchronization stopped.");
        });

        syncThread.start();
    }

    @Override
    public void stop() {
        running.set(false);
        if (syncThread != null && syncThread.isAlive()) {
            syncThread.interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        FileSyncTask task = new FileSyncTask("/home/stirk/source_java", "/home/stirk/target_java");

        task.start();

        Thread.sleep(15000);
        task.stop();
    }
}
