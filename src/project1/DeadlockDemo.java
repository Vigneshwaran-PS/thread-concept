package project1;

import java.lang.management.ManagementFactory;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;

public class DeadlockDemo {

    private static Object a = new Object();
    private static Object b = new Object();

    public static void main(String[] args) throws InterruptedException {

        CountDownLatch countDownLatch = new CountDownLatch(2);
        Thread t1 = new Thread(() -> method(a,b,countDownLatch));
        Thread t2 = new Thread(() -> method(b,a,countDownLatch));

        t1.setDaemon(true);
        t2.setDaemon(true);

        t1.start();
        t2.start();
        
        for (int i = 0; i < 10; i++) {
            Thread.sleep(100);
            System.out.println("T1 status : " + t1.getState());
            System.out.println("T2 status : " + t2.getState());
        }

        System.out.println(Arrays.toString(ManagementFactory.getThreadMXBean().findDeadlockedThreads()));

    }

    public static void method(Object a, Object b,CountDownLatch countDownLatch) {

        synchronized (a){
            System.out.println("Thread " + Thread.currentThread().getName() + " acquired first lock");

            countDownLatch.countDown();
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            synchronized (b){
                System.out.println("Thread " + Thread.currentThread().getName() + " acquired first lock");
            }
        }
    }
}
