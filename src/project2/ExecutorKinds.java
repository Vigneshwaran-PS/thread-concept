package project2;

import java.util.concurrent.*;

public class ExecutorKinds {

    public static void main(String[] args) {
        show("newFixedThreadPool(2)", Executors.newFixedThreadPool(2));
        show("newSingleThreadExecutor()", Executors.newSingleThreadExecutor());
        show("newCachedThreadPool()", Executors.newCachedThreadPool());
        show("newScheduledThreadPool(2)", Executors.newScheduledThreadPool(2));
        show("newSingleThreadScheduledExecutor()", Executors.newSingleThreadScheduledExecutor());
        show("new ThreadPoolExecutor(2, 4, ...)",
                new ThreadPoolExecutor(2, 4, 30, TimeUnit.SECONDS, new ArrayBlockingQueue<>(10)));
    }

    static void show(String label, ExecutorService pool) {
        System.out.println(label);
        String type = pool.getClass().getSimpleName();
        if (pool instanceof ThreadPoolExecutor tpe) {
            int max = tpe.getMaximumPoolSize();
            type += ", core=" + tpe.getCorePoolSize()
                    + ", max=" + (max == Integer.MAX_VALUE ? "unlimited" : max)
                    + ", queue=" + tpe.getQueue().getClass().getSimpleName();
        }

        System.out.println("  class:   " + type);
        pool.execute(() -> System.out.println("  task on: " + Thread.currentThread().getName()));
        pool.close();                                  // waits for the task, then shuts down
    }
}
