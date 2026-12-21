package project2;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class SingleExecutor {

    public static void main(String[] args) throws InterruptedException {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        for(int i=0; i<=10; i++){
            int task = i;
            executor.execute(() -> System.out.println("Task : " + task + " " + Thread.currentThread().getName()));
        }

        for (int i=1; i<=10; i++){
            Thread.sleep(10);
            System.out.println("terminated :: "+ executor.isTerminated());
            System.out.println("shutdown :: "+ executor.isTerminated());
        }

        executor.shutdown();
    }
}
