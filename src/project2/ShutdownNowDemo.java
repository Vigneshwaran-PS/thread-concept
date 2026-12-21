package project2;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ShutdownNowDemo {
    public static void main(String[] args) throws InterruptedException {
        var pool = Executors.newSingleThreadExecutor();
        var started = new CountDownLatch(1);
        var release = new CountDownLatch(1);

        pool.execute(() -> {
            started.countDown();
            try {
                release.await();
            } catch (InterruptedException e) {
                System.out.println("Task 1 was interrupted");
                Thread.currentThread().interrupt();
            }
        });

        pool.execute(() -> System.out.println("Task 2 ran"));

        try {
            started.await();
        } finally {
            System.out.println("Tasks that never started: " + pool.shutdownNow().size());
            release.countDown();
        }

        pool.awaitTermination(5, TimeUnit.SECONDS);
    }
}
