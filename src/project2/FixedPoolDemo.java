package project2;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FixedPoolDemo {

    public static void main(String[] args) {

        long start = System.currentTimeMillis();
        try (ExecutorService pool = Executors.newFixedThreadPool(2)) {
            for (int i = 1; i <= 6; i++) {
                int task = i;
                pool.execute(() -> {
                    System.out.println("Task " + task + " on " + Thread.currentThread().getName());
                    sleep(1_000);
                });
            }

            System.out.println("main: all 6 tasks handed to the pool");
        }

        System.out.println("Elapsed = " + (System.currentTimeMillis() - start) + " ms");
    }

    static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}