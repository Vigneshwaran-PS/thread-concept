package project1;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class VirtualThreadComparisonDemo {

    public static void main(String[] args) throws InterruptedException {

        long start = System.nanoTime();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 6; i++) {
                int task = i;
                executor.execute(() -> test(task));
            }
        } // close() waits here for all six tasks to finish.

        long elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
        System.out.println("Elapsed: " + elapsedMs + " ms");

    }

    private static void test(int task) {
        try {
            Thread.sleep(1_000);
            System.out.println("Task : "+task + " Thread name :" + Thread.currentThread().getName());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
