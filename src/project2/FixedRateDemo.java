package project2;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class FixedRateDemo {
    public static void main(String[] args) throws InterruptedException {
        try (ScheduledExecutorService scheduler =
                     Executors.newSingleThreadScheduledExecutor()) {
            long start = System.currentTimeMillis();
            scheduler.scheduleAtFixedRate(() -> check(start),
                    0, 1, TimeUnit.SECONDS);

            Thread.sleep(5_500); // Observe a few runs before closing.

            System.out.println("Try block continued");
        }

        System.out.println("Main continued");
    }

    private static void check(long start) {
        System.out.println("Check started at " + (System.currentTimeMillis() - start) + " ms");
        try {
            Thread.sleep(500); // Simulate the check taking half a second.
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
