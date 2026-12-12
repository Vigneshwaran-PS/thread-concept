package project1;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FixedThreadPoolDemo {

    public static void main(String[] args) throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i = 0; i < 6; i++) {
            int task = i;
            executor.execute(() -> test(task));
        }

        executor.shutdown();

        for(int i=0; i<=10; i++){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Terminated : "+executor.isTerminated());
            System.out.println("Shutdown : "+executor.isShutdown());
        }

        executor.awaitTermination(5, TimeUnit.SECONDS);
    }


    public static void test(int task){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Task : "+task);
    }
}
