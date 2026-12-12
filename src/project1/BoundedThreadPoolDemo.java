package project1;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class BoundedThreadPoolDemo {

    public static void main(String[] args) {

        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
                2,
                4,
                10,
                TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(2),
                new ThreadPoolExecutor.AbortPolicy()
        );


        for(int i=1; i<=10; i++){
            int task = i;
            try {
                threadPoolExecutor.execute(() -> test(task));
            }catch (Exception e){
                System.err.println("Exception occured: "+e);
            }
        }

        threadPoolExecutor.shutdown();
    }

    private static void test(int task) {
        System.out.println("Task : "+ task + "Thread name : " + Thread.currentThread().getName());
    }
}
