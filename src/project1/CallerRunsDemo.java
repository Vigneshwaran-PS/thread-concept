package project1;

import java.util.concurrent.*;

public class CallerRunsDemo {

    public static void main(String[] args) throws InterruptedException {

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                2,
                4,
                10,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(2),
                new ThreadPoolExecutor.CallerRunsPolicy()
        );
        try {
            for (int i = 1; i <= 10; i++) {
                int taskNumber = i;
                String outcome;

                try {
                    executor.execute(() -> runTask(taskNumber));
                    outcome = "accepted";
                } catch (RejectedExecutionException e) {
                    outcome = "rejected";
                }

                System.out.printf("Task %d %s | pool size=%d | queue size=%d%n",
                        taskNumber, outcome,
                        executor.getPoolSize(), executor.getQueue().size());
            }

        } finally {
            executor.shutdown();
        }

        boolean terminated = executor.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("Terminated: " + terminated);
    }

    private static void runTask(int taskNumber) {
        try {
            Thread.sleep(3000);
            System.out.printf("Task %d ran on %s%n",
                    taskNumber, Thread.currentThread().getName());
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
}
