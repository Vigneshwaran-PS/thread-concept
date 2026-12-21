package project2;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class CallerPolicyDemo {

    public static void main(String[] args) {
        try (var pool = new ThreadPoolExecutor(
                1, 1, 0, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(1),
                new ThreadPoolExecutor.CallerRunsPolicy())) {
            for (int task = 1; task <= 4; task++) {
                int id = task;
                pool.execute(() -> work(id));
                System.out.println("main submitted task " + id);
            }
        }
    }

    private static void work(int id) {
        System.out.println("Task " + id + " runs on " + Thread.currentThread().getName());
        try {
            Thread.sleep(1_000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
