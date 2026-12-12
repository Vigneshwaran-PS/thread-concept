package project1;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FixedThreadPoolDemo {

    public static void main(String[] args) throws InterruptedException {

        long start = System.currentTimeMillis();
        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i = 0; i < 6; i++) {
            int task = i;
            executor.execute(() -> test(task));
        }

        executor.shutdown();

        boolean terminated = executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Terminated : "+ terminated);

        long end = System.currentTimeMillis();

        System.out.println("Total time taken: "+(end-start + " ms"));
    }


    public static void test(int task){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Task : "+task + "::::::::::::" + Thread.currentThread().getName());
    }
}
