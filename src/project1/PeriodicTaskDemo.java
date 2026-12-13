package project1;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.*;

public class PeriodicTaskDemo {

    private final static CountDownLatch countDownLatch = new CountDownLatch(10);
    public static void main(String[] args) {

        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(2);
        try {

            executorService.scheduleAtFixedRate(
                    PeriodicTaskDemo::test1,
                    5,
                    5,
                    TimeUnit.SECONDS
            );

            executorService.scheduleWithFixedDelay(
                    PeriodicTaskDemo::test2,
                    0,
                    3,
                    TimeUnit.SECONDS
            );

            countDownLatch.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("Finally blocked executed");
            executorService.shutdown();
        }
    }

    private static void test1() {
        try {
            Thread.sleep(10000);
            System.err.println("Fixed rate scheduler block executed:::::::::::"+ Thread.currentThread().getName());
            countDownLatch.countDown();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static void test2() {
        try {
            Thread.sleep(1000);
            System.out.println("Fixed delay schedule block executed:::::::::::"+ Thread.currentThread().getName());
            countDownLatch.countDown();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
