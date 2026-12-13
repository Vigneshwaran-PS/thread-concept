package project1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadLocalDemo {

    private static final ThreadLocal<Integer> threadLocal = new ThreadLocal<>();

    public static void main(String[] args) throws InterruptedException {

        try (ExecutorService executorService = Executors.newSingleThreadExecutor()){

            executorService.submit(() -> {
               try {
                   threadLocal.set(100);
                   System.out.println("Thread name : " + Thread.currentThread().getName() + " value : "+threadLocal.get());
               }finally {
                   threadLocal.remove();
               }
            });

            executorService.submit(() -> {
                System.out.println("Thread name : " + Thread.currentThread().getName() + " value : "+threadLocal.get());
            });
        }
    }
}
