package project1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class SemaphoreDemo {

    private final static Semaphore semaphore = new Semaphore(2);

    public static void main(String[] args) throws InterruptedException {

        try(ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 0; i < 6; i++) {
                int task = i;
                executorService.submit(() -> test(task));
            }
        }
    }

    private static void test(int task) {
        try {
            semaphore.acquire();
            Thread.sleep(1000);
            System.out.println("Task : "+task + " Thread name: "+Thread.currentThread().getName());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            semaphore.release();
        }
    }

}
