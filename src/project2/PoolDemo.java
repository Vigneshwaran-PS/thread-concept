package project2;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class PoolDemo {

    private final static int CORE_POOL_SIZE = 2;
    private final static int MAX_POOL_SIZE = 5;
    private final static int QUEUE_SIZE = 10;
    private final static int KEEP_ALIVE_TIME = 10;

    public static void main(String[] args) {
//
//        try(ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
//                CORE_POOL_SIZE,
//                MAX_POOL_SIZE,
//                KEEP_ALIVE_TIME,
//                TimeUnit.SECONDS,
//                new ArrayBlockingQueue<>(QUEUE_SIZE),
//                threadFactory(),
//                new ThreadPoolExecutor.AbortPolicy()
//        )){
//
//            System.out.println("Active pool "+threadPoolExecutor.getActiveCount());
//            System.out.println("Pool size "+threadPoolExecutor.getPoolSize());
//            System.out.println("Core Pool size "+threadPoolExecutor.getCorePoolSize());
//            System.out.println("Max Pool size "+threadPoolExecutor.getMaximumPoolSize());
//
//            for (int i=1; i <= 6; i++){
//                int task = i;
//                threadPoolExecutor.submit(() -> System.out.println("Task :: "+ task + " --> " + Thread.currentThread().getName()));
//            }
//
//        }

        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
                CORE_POOL_SIZE,
                MAX_POOL_SIZE,
                KEEP_ALIVE_TIME,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(QUEUE_SIZE),
                threadFactory(),
                new ThreadPoolExecutor.AbortPolicy()
        );

        System.out.println("Active pool "+threadPoolExecutor.getActiveCount());
        System.out.println("Pool size "+threadPoolExecutor.getPoolSize());
        System.out.println("Core Pool size "+threadPoolExecutor.getCorePoolSize());
        System.out.println("Max Pool size "+threadPoolExecutor.getMaximumPoolSize());

        for (int i=1; i <= 6; i++){
            int task = i;
            threadPoolExecutor.submit(
                    () -> {
                        System.out.println("Task :: " + task + " " + Thread.currentThread().getName());
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    });
        }



    }



    public static ThreadFactory threadFactory(){
        AtomicInteger atomicInteger = new AtomicInteger();
        return new ThreadFactory() {
            @Override
            public Thread newThread(Runnable r) {
                Thread thread = new Thread(r);
                thread.setName("custom_"+atomicInteger.getAndIncrement());
                return thread;
            }
        };
    }
}
