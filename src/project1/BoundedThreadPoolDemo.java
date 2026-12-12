package project1;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class BoundedThreadPoolDemo {

    public static void main(String[] args) throws InterruptedException {
        CountDownLatch releaseWorkers = new CountDownLatch(1);

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                2,
                4,
                10,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(2),
                new ThreadPoolExecutor.AbortPolicy()
        );
        try {
            for (int i = 1; i <= 10; i++) {
                int taskNumber = i;
                String outcome;

                try {
                    executor.execute(() -> runTask(taskNumber, releaseWorkers));
                    outcome = "accepted";
                } catch (RejectedExecutionException e) {
                    outcome = "rejected";
                }

                System.out.printf("Task %d %s | pool size=%d | queue size=%d%n",
                        taskNumber, outcome,
                        executor.getPoolSize(), executor.getQueue().size());
            }
        } finally {
            releaseWorkers.countDown();
            executor.shutdown();
        }

        boolean terminated = executor.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("Terminated: " + terminated);
    }

    private static void runTask(int taskNumber, CountDownLatch releaseWorkers) {
        try {
            releaseWorkers.await();
            System.out.printf("Task %d ran on %s%n",
                    taskNumber, Thread.currentThread().getName());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}